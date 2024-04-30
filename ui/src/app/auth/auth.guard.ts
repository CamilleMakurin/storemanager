import { inject } from '@angular/core';
import { CanMatchFn, Router } from '@angular/router';
import { Store } from '@ngrx/store';
import { map, take } from 'rxjs';
import { AppState } from '../store/app.reducer';

export const authGuard: CanMatchFn = (route, segments) => {
  const router = inject(Router)
  const store = inject(Store<AppState>)

  return store.select('auth').pipe(
    take(1),
    map(authState => {
      return authState.user
    }),
    map(user => {
      const isAuth = !!user
      if (isAuth) {
        return true
      }
      return router.createUrlTree(['/auth'])
    }))
};
