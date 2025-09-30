import { CanActivateFn, Router } from '@angular/router';
import { inject, PLATFORM_ID } from '@angular/core';
import { isPlatformBrowser } from '@angular/common';

export const authGuard: CanActivateFn = (route, state) => {
  const platform = inject(PLATFORM_ID);
  const router = inject(Router);

  if(isPlatformBrowser(platform)){
    const token = localStorage.getItem("token");
    if(token){
      console.log("access granted");
      return true;
    }
  }

  console.log("access denied");
  router.navigate(['login']);
  return false;
};
