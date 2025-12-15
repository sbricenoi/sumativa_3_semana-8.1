import { Routes } from '@angular/router';

export const routes: Routes = [
  {
    path: '',
    redirectTo: 'login',
    pathMatch: 'full'
  },
  {
    path: 'login',
    loadComponent: () => import('./components/login/login.component').then(m => m.LoginComponent)
  },
  {
    path: 'maquinarias',
    loadComponent: () => import('./components/maquinarias/maquinarias.component').then(m => m.MaquinariasComponent)
  },
  {
    path: 'reservas',
    loadComponent: () => import('./components/reservas/reservas.component').then(m => m.ReservasComponent)
  },
  {
    path: '**',
    redirectTo: 'login'
  }
];

