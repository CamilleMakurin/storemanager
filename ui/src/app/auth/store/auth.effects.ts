import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Router } from '@angular/router';
import { Actions, createEffect, ofType } from '@ngrx/effects';
import { catchError, map, of, switchMap, tap } from 'rxjs';
import { environment } from '../../../environments/environment';
import { ApiPaths } from '../../shared/enums/api-paths';
import { AuthService } from '../auth.service';
import { User } from '../user.model';
import { loginFail, loginStart, loginSuccess } from './auth.actions';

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

  constructor(
    private actions$: Actions,
    private http: HttpClient,
    private router: Router,
    private authService: AuthService,
  ) {
  }
}

