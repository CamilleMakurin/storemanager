import { inject } from '@angular/core';
import { CanActivateFn, Router } from '@angular/router';
import { Store } from '@ngrx/store';
import { map, take } from 'rxjs';
import { AppState, selectAuth } from '../reducers';

export const authGuard: CanActivateFn = (route, state) => {
  const router = inject(Router)
  const store = inject(Store<AppState>)

  return store.select(selectAuth).pipe(
    take(1),
    map(authState => authState.user),
    map(user => {
      const isAuth = !!user
      if (isAuth) {
        return true
      }
      return router.createUrlTree(['/auth'])
    }),
  )
};
