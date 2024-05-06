import { isDevMode } from '@angular/core';
import { ActionReducerMap, createSelector, MetaReducer } from '@ngrx/store';
import { authReducer, AuthState } from '../auth/store/auth.reducer';

export interface AppState {
  auth: AuthState
}

export const reducers: ActionReducerMap<AppState> = {
  auth: authReducer,
};

export const metaReducers: MetaReducer<AppState>[] = isDevMode() ? [] : [];

export const selectAuthState = (state: AppState) => state.auth;

export const selectAuth = createSelector(
  selectAuthState,
  (state: AuthState) => state,
);

export const selectUserData = createSelector(
  selectAuthState,
  (state: AuthState) => state.user,
);
