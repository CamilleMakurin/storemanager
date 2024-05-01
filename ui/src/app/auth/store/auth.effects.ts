import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Router } from '@angular/router';
import { Actions, createEffect, ofType } from '@ngrx/effects';
import { catchError, map, of, switchMap, tap } from 'rxjs';
import { environment } from '../../../environments/environment';
import { ApiPaths } from '../../shared/enums/api-paths';
import { AuthService } from '../auth.service';
import { User } from '../user.model';
import {
  autoLogin,
  loginFail,
  loginStart,
  loginSuccess,
  logout,
  signUpStart,
  signUpSuccess,
} from './auth.actions';

export interface AuthResponseData {
  token: string;
}

const handleLogin = (
  username: string,
  token: string,
) => {
  const expirationDate = new Date(new Date().getTime() + 1000 * 1000);
  const user = new User(username, token, expirationDate);
  localStorage.setItem('userData', JSON.stringify(user));
  return loginSuccess({ username, token, expirationDate, redirect: true });
}

const handleSignUp = (
  username: string,
  token: string,
) => {
  const expirationDate = new Date(new Date().getTime() + 1000 * 1000);
  const user = new User(username, token, expirationDate);
  localStorage.setItem('userData', JSON.stringify(user));
  return signUpSuccess({ username, token, expirationDate, redirect: true });
}

const handleError = (errorRes: any) => {
  let errorMessage = 'An unknown error occurred!';
  if (!errorRes.error || !errorRes.error.error) {
    return of(loginFail({ error: errorMessage }));
  }
  errorMessage = errorRes.error.error;
  return of(loginFail({ error: errorMessage }));
}

@Injectable()
export class AuthEffects {

  baseUrl = environment.baseUrl

  authLogin$ = createEffect(() =>
    this.actions$.pipe(
      ofType(loginStart),
      switchMap(authAction => {
        const url = `${this.baseUrl}/${ApiPaths.LOGIN}`;
        return this.http.post<AuthResponseData>(
          url, {
            name: authAction.username,
            password: authAction.password,
          },
        )
          .pipe(
            tap(responseData => {
              this.authService.setLogoutTimer(1000000);
            }),
            map(responseData => {
              return handleLogin(
                authAction.username,
                responseData.token,
              )
            }),
            catchError(errorResponse => {
              return handleError(errorResponse);
            }),
          )
      }),
    ),
  )

  authSignup$ = createEffect(() =>
    this.actions$.pipe(
      ofType(signUpStart),
      switchMap(authAction => {
        const url = `${this.baseUrl}/${ApiPaths.USER}/create`;
        return this.http.post<AuthResponseData>(
          url, {
            name: authAction.username,
            password: authAction.password,
          },
        )
          .pipe(
            tap(responseData => {
              this.authService.setLogoutTimer(1000000);
            }),
            map(responseData => {
              return handleSignUp(
                authAction.username,
                responseData.token,
              )
            }),
            catchError(errorResponse => {
              return handleError(errorResponse);
            }),
          )
      }),
    ),
  )

  autoLogin$ = createEffect(() =>
    this.actions$.pipe(
      ofType(autoLogin),
      map(() => {
        const userData: {
          user: string;
          _token: string;
          _tokenExpirationDate: string;
        } = JSON.parse(localStorage.getItem('userData')!)
        if (!userData) {
          return { type: 'DUMMY' }
        }

        const loadedUser = new User(
          userData.user,
          userData._token,
          new Date(userData._tokenExpirationDate),
        );

        if (loadedUser.token) {
          const expirationDuration =
            new Date(userData._tokenExpirationDate).getTime() -
            new Date().getTime()
          this.authService.setLogoutTimer(expirationDuration)
          return loginSuccess({
            username: loadedUser.user,
            token: loadedUser.token,
            expirationDate: new Date(userData._tokenExpirationDate),
            redirect: false,
          })
        }
        return { type: 'DUMMY' };
      }),
    ),
  )

  authLogout$ = createEffect(() =>
      this.actions$.pipe(
        ofType(logout),
        tap(() => {
          this.authService.clearLogoutTimer()
          localStorage.removeItem('userData')
          this.router.navigate(['/auth'])
        }),
      ),
    { dispatch: false },
  )

  constructor(
    private actions$: Actions,
    private http: HttpClient,
    private router: Router,
    private authService: AuthService,
  ) {
  }
}

