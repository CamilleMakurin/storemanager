import { NgIf } from '@angular/common';
import { Component, ViewChild } from '@angular/core';
import { FormsModule, NgForm } from '@angular/forms';
import { Router } from '@angular/router';
import { Store } from '@ngrx/store';
import { Subscription } from 'rxjs';
import { selectAuth, AppState } from '../../reducers';
import { AlertComponent } from '../../shared/alert/alert.component';
import { LoadingSpinnerComponent } from '../../shared/loading-spinner/loading-spinner.component';
import { PlaceholderDirective } from '../../shared/placeholder.directive';
import { loginSuccess } from '../store/auth.actions';
import { AuthState } from '../store/auth.reducer';

@Component({
  selector: 'store-manager-login',
  standalone: true,
  imports: [
    PlaceholderDirective,
    LoadingSpinnerComponent,
    FormsModule,
    NgIf,
  ],
  templateUrl: './login.component.html',
  styleUrl: './login.component.scss',
})
export class LoginComponent {
  isLoginMode = true
  isLoading = false;
  error: string | null = null;
  @ViewChild(PlaceholderDirective, { static: false }) alertHost: PlaceholderDirective | undefined;

  private closeSub: Subscription | undefined
  private storeSub: Subscription | undefined

  constructor(
    private router: Router,
    private store: Store<AppState>,
  ) {
  }

  ngOnInit(): void {
    this.storeSub = this.store.select(selectAuth).subscribe(authState => {
      this.isLoading = authState.loading
      this.error = authState.authError
      if (this.error) {
        this.showErrorAlert(this.error);
      }
    })
  }

  onSwitchMode() {
    this.isLoginMode = !this.isLoginMode
  }

  onSubmit(form: NgForm) {

    // if (form.invalid) {
    //   return
    // }
    // const email = form.value.email
    // const password = form.value.password
    //
    // if (this.isLoginMode) {
    //   this.store.dispatch(
    //     loginStart({
    //       email: email,
    //       password: password
    //     })
    //   )
    // } else {
    //   this.store.dispatch(
    //     signupStart({
    //       email: email,
    //       password: password
    //     })
    //   )
    // }

    form.reset()
  }

  private showErrorAlert(message: string) {
    const hostViewContainerRef = this.alertHost!.viewContainerRef
    hostViewContainerRef.clear()

    const componentRef = hostViewContainerRef.createComponent<AlertComponent>(AlertComponent)

    componentRef.instance.message = message
    this.closeSub = componentRef.instance.close.subscribe(() => {
      this.closeSub!.unsubscribe()
      hostViewContainerRef.clear()
    })
  }
}
