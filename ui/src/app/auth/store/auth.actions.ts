import { createAction, props } from '@ngrx/store';

export const loginStart = createAction(
  '[Auth] Login Start',
  props<{
    user: string;
    password: string
  }>()
)

export const loginSuccess = createAction(
  '[Auth] Login Success',
  props<{
    user: string;
    token: string;
    expirationDate: Date;
    redirect: boolean
  }>()
)

export const loginFail = createAction(
  '[Auth] Login Fail',
  props<{ error: string }>()
)

export const signUpStart = createAction(
  '[Auth] Sign Up Start',
  props<{
    user: string;
    password: string
  }>()
)

export const signUpSuccess = createAction(
  '[Auth] Sign Up Success',
  props<{
    user: string;
    token: string;
    expirationDate: Date;
    redirect: boolean
  }>()
)

export const signUpFail = createAction(
  '[Auth] Sign Up Fail',
  props<{ error: string }>()
)

export const clearError = createAction(
  '[Auth] Clear Error'
)

export const autoLogin = createAction(
  '[Auth] Auto Login'
)
