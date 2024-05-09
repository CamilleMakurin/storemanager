import { createReducer, on } from '@ngrx/store';
import { User } from '../user.model';
import {
  clearError,
  loginFail,
  loginStart,
  loginSuccess, logout,
  signUpFail,
  signUpStart,
  signUpSuccess,
} from './auth.actions';

export interface AuthState {
  user: User | null;
  authError: string | null;
  loading: boolean;
}

const initialState: AuthState = {
  user: null,
  authError: null,
  loading: false,
}

export const authReducer = createReducer(
  initialState,
  on(
    loginStart,
    signUpStart,
    (state) => ({
      ...state,
      authError: null,
      loading: true,
    }),
  ),
  on(
    loginSuccess,
    signUpSuccess,
    (state, action) => {
      const user = new User(
        action.username,
        action.token,
        action.expirationDate,
      )
      return {
        ...state,
        user: user,
        authError: null,
        loading: false,
      }
    },
  ),
  on(
    loginFail,
    signUpFail,
    (state, action) => ({
      ...state,
      user: null,
      authError: action.error,
      loading: false,
    }),
  ),
  on(
    clearError,
    (state) => ({
      ...state,
      authError: null,
    }),
  ),
  on(
    logout,
    (state) => {
      return {
        ...state,
        user: null
      }
    }
  ),
)
