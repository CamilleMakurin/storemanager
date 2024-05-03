import { Routes } from '@angular/router';
import { authGuard } from './auth/auth.guard';
import { LoginComponent } from './auth/login/login.component';
import { DashboardComponent } from './dashboard/dashboard.component';

export const routes: Routes = [
  { path: '',
    canActivate: [authGuard],
    component: DashboardComponent
  },
  { path: 'auth', component: LoginComponent },
];
