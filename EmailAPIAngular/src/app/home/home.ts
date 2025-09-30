import { Component, inject } from '@angular/core';
import { MatSnackBar } from '@angular/material/snack-bar';

@Component({
  selector: 'app-home',
  standalone: false,
  templateUrl: './home.html',
  styleUrl: './home.css'
})
export class Home {

  private snackbar : MatSnackBar = inject(MatSnackBar);

  openSnackBar(message:string, action:string){
      this.snackbar.open(message, action, {
        duration:3000,
      });
  }

}
