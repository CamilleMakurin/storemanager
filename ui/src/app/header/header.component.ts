import { NgIf } from '@angular/common';
import { Component, OnDestroy, OnInit } from '@angular/core';
import { Store } from '@ngrx/store';
import { map, Subscription } from 'rxjs';
import { logout } from '../auth/store/auth.actions';
import { AppState } from '../reducers';
import { DropdownDirective } from '../shared/dropdown.directive';

@Component({
  selector: 'store-manager-header',
  standalone: true,
  imports: [
    DropdownDirective,
    NgIf,
  ],
  templateUrl: './header.component.html',
  styleUrl: './header.component.scss'
})
export class HeaderComponent implements OnInit, OnDestroy {
  isAuthenticated = false
  private userSubscription: Subscription | undefined

  constructor(
    private store: Store<AppState>,
  ) {
  }

  ngOnInit(): void {
    this.userSubscription = this.store
      .select('auth')
      .pipe(map(authState => authState.user))
      .subscribe(user => {
        this.isAuthenticated = !!user
        console.log('isAuthenticated: ' + !!user)
      })
  }

  ngOnDestroy(): void {
    this.userSubscription!.unsubscribe()
  }

  onLogout() {
    this.store.dispatch(logout())
  }

}
