import { provideHttpClient } from '@angular/common/http';
import { ApplicationConfig, isDevMode } from '@angular/core';
import { provideRouter } from '@angular/router';
import { provideEffects } from '@ngrx/effects';
import { provideRouterStore } from '@ngrx/router-store';
import { provideStore } from '@ngrx/store';
import { provideStoreDevtools } from '@ngrx/store-devtools';

import { routes } from './app.routes';
import { authInterceptorProvider } from './auth/auth.interceptor';
import { AuthEffects } from './auth/store/auth.effects';
import { reducers } from './reducers';

export const appConfig: ApplicationConfig = {
  providers: [
    authInterceptorProvider,
    provideRouter(routes),
    provideStore(reducers),
    provideEffects([AuthEffects]),
    provideRouterStore(),
    provideStoreDevtools({ maxAge: 25, logOnly: !isDevMode() }),
    provideHttpClient(),
  ],
};
