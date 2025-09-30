import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';
import { Email } from './email/email';
import { Home } from './home/home';
import { Login } from './login/login';
import { Dashboard } from './dashboard/dashboard';
import { authGuard } from './service/auth-guard';

const routes: Routes = [
  {
    path:"sendEmail",
    component:Email,
    pathMatch:"full",
    canActivate:[authGuard]
  },
  {
    path:"login",
    component:Login,
    pathMatch:"full"
  },
  {
    path:"Home",
    component:Home,
    pathMatch:"full",
    canActivate:[authGuard]
  },
  {
    path:"",
    component:Dashboard,
    pathMatch:"full"
  }

];

@NgModule({
  imports: [RouterModule.forRoot(routes)],
  exports: [RouterModule]
})
export class AppRoutingModule { }
