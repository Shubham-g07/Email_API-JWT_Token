import { HttpClient } from '@angular/common/http';
import { Injectable, Inject, PLATFORM_ID } from '@angular/core';
import { isPlatformBrowser } from '@angular/common';
import { BehaviorSubject } from 'rxjs';

import { Router } from '@angular/router';

@Injectable({
  providedIn: 'root'
})
export class Backend {
  private baseUrl: string = "http://localhost:8080";
  private tokenurl: string = "http://localhost:9595";
  
  private loggedInSubject = new BehaviorSubject<boolean>(false);
  
  public isLoggedIn$ = this.loggedInSubject.asObservable();

  constructor(
    private http: HttpClient,
    private router: Router,
    @Inject(PLATFORM_ID) private platformId: Object
  ) {
    if (isPlatformBrowser(this.platformId)) {
      const token = localStorage.getItem("token");
      this.loggedInSubject.next(!!token);
    }
  }

  sendEmail(data: any) {
    const headers = { 'Authorization': `Bearer ${this.getToken()}` };
    return this.http.post(`${this.baseUrl}/sendEmail`, data, {headers});
  }

  generateToken(username: string, password: string) {
    return this.http.post(`${this.tokenurl}/token`, { username, password });
  }

  loginUser(token: string) {
    if (isPlatformBrowser(this.platformId)) {
      localStorage.setItem("token", token);
      this.loggedInSubject.next(true);
    }
  }

  logout() {
    if (isPlatformBrowser(this.platformId)) {
      localStorage.removeItem("token");
      this.loggedInSubject.next(false);
      this.router.navigate(['/login']);
    }
  }

  getToken() {
    if (isPlatformBrowser(this.platformId)) {
      return localStorage.getItem("token");
    }
    return null;
  }
  

  isLoggedIn(): boolean {
    if (isPlatformBrowser(this.platformId)) {
      let token = localStorage.getItem("token");
      return !!token;
    }
    return false;
  }
}