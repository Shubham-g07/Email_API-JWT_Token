// src/app/navbar/navbar.ts
import { Component, OnInit, OnDestroy } from '@angular/core';
import { Backend } from '../service/backend';
import { Subscription } from 'rxjs';

@Component({
  selector: 'app-navbar',
  standalone: false,
  templateUrl: './navbar.html',
  styleUrls: ['./navbar.css']
})
export class Navbar implements OnInit, OnDestroy {
  public isLoggedIn = false;
  private authSubscription!: Subscription;

  constructor(private backend: Backend) {}

 ngOnInit(): void {
  this.authSubscription = this.backend.isLoggedIn$.subscribe(loggedIn => {
    setTimeout(() => {
      this.isLoggedIn = loggedIn;
    });
  });
}


  ngOnDestroy(): void {
    
    if (this.authSubscription) {
      this.authSubscription.unsubscribe();
    }
  }

  logout(): void {
    this.backend.logout();
  }
}