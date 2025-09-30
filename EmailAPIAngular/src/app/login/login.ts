import { Component } from '@angular/core';
import { Backend } from '../service/backend';
import { Router } from '@angular/router';

@Component({
  selector: 'app-login',
  standalone: false,
  templateUrl: './login.html',
  styleUrl: './login.css'
})
export class Login {
  hide = true;
  
  constructor(private backend:Backend, private router:Router) { }
  credentials ={
    username:'',
    password:''
  }

  onSubmit(){
    console.log("login form submitted");
    console.log(this.credentials);
    this.backend.generateToken(this.credentials.username, this.credentials.password).subscribe({
      next: (response:any) => {
        console.log("success");
        localStorage.setItem("token", response.token);
        this.router.navigate(['/Home']);
      },
      error: (error:any) => {
        console.log("error while generating token");
      }
    });
  }






}
