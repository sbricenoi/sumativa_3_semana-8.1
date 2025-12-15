import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { Router, RouterLink } from '@angular/router';
import { AuthService } from '../../core/services/auth.service';

@Component({
  selector: 'app-header',
  standalone: true,
  imports: [CommonModule, RouterLink],
  template: `
    <header class="header">
      <div class="container">
        <div class="header-content">
          <h1 class="logo">🚜 Arriendo Maquinaria</h1>
          <nav *ngIf="isAuthenticated">
            <a routerLink="/maquinarias" class="nav-link">Maquinarias</a>
            <a routerLink="/reservas" class="nav-link">Mis Reservas</a>
            <span class="user-info">{{ username }}</span>
            <button (click)="logout()" class="btn btn-danger">Cerrar Sesión</button>
          </nav>
        </div>
      </div>
    </header>
  `,
  styles: [`
    .header {
      background: rgba(255, 255, 255, 0.95);
      box-shadow: 0 2px 10px rgba(0, 0, 0, 0.1);
      padding: 15px 0;
      position: sticky;
      top: 0;
      z-index: 1000;
    }
    .header-content {
      display: flex;
      justify-content: space-between;
      align-items: center;
    }
    .logo {
      color: #667eea;
      font-size: 24px;
      font-weight: bold;
    }
    nav {
      display: flex;
      gap: 20px;
      align-items: center;
    }
    .nav-link {
      color: #333;
      text-decoration: none;
      padding: 8px 16px;
      border-radius: 5px;
      transition: background 0.3s;
    }
    .nav-link:hover {
      background: #f0f0f0;
    }
    .user-info {
      color: #667eea;
      font-weight: 500;
    }
  `]
})
export class HeaderComponent implements OnInit {
  isAuthenticated = false;
  username = '';

  constructor(
    private authService: AuthService,
    private router: Router
  ) {}

  ngOnInit(): void {
    this.authService.isAuthenticated$.subscribe(auth => {
      this.isAuthenticated = auth;
      if (auth) {
        this.username = this.authService.getUsername() || '';
      }
    });
  }

  logout(): void {
    this.authService.logout();
    this.router.navigate(['/login']);
  }
}

