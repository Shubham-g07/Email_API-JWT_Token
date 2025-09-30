import { Component, inject } from '@angular/core';
import { Backend } from '../service/backend';
import { response } from 'express';
import { error } from 'console';
import { MatSnackBar } from '@angular/material/snack-bar';
import { finalize } from 'rxjs';

@Component({
  selector: 'app-email',
  standalone: false,
  templateUrl: './email.html',
  styleUrls: ['./email.css']
})
export class Email {

  private snackbar : MatSnackBar = inject(MatSnackBar);

  openSnackBar(message:string, action:string){
      this.snackbar.open(message, action, {
        duration:3000,
      });
  }

  constructor(private backend:Backend) { }

  data = {
    to:"",
    subject:"",
    msg:""
  }

  flag:boolean = true;

  doSubmit() {
    console.log("form submitted", this.data);
    this.flag = false;

    if( this.data.to == '' || this.data.subject == '' || this.data.msg == ''){
      this.openSnackBar("Invalid details" , "retry");
      this.flag = true;
      return;
      }

      this.backend.sendEmail(this.data)
      .pipe(
        finalize(() => {
          this.flag = true;
        })
      )
      .subscribe({
        next: (response) => {
          this.openSnackBar('Email sent successfully', 'OK');
        },
        error: (error) => {
          this.openSnackBar('Failed to send email', 'Retry');
        },
        complete() {
          console.log("Email sent successfully");
        }
      });

  }
  
}