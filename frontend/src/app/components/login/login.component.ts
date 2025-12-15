import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { Router } from '@angular/router';
import { AuthService } from '../../core/services/auth.service';
import { LoginRequest } from '../../core/models/auth.model';

@Component({
  selector: 'app-login',
  standalone: true,
  imports: [CommonModule, FormsModule],
  template: `
    <div class="login-container">
      <div class="login-card">
        <h2 class="text-center">Iniciar Sesión</h2>
        <p class="text-center" style="color: #666; margin-bottom: 30px;">
          Sistema de Arriendo de Maquinaria Agrícola
        </p>

        <div *ngIf="error" class="alert alert-error">
          {{ error }}
        </div>

        <form (ngSubmit)="onSubmit()">
          <div class="form-group">
            <label for="username">Usuario</label>
            <input 
              type="text" 
              id="username"
              class="form-control" 
              [(ngModel)]="credentials.username"
              name="username"
              required
              placeholder="Ingrese su usuario">
          </div>

          <div class="form-group">
            <label for="password">Contraseña</label>
            <input 
              type="password" 
              id="password"
              class="form-control" 
              [(ngModel)]="credentials.password"
              name="password"
              required
              placeholder="Ingrese su contraseña">
          </div>

          <button type="submit" class="btn btn-primary" style="width: 100%;" [disabled]="loading">
            {{ loading ? 'Ingresando...' : 'Ingresar' }}
          </button>
        </form>

        <div class="test-users">
          <h4>Usuarios de Prueba:</h4>
          <p><strong>Admin:</strong> admin / admin123</p>
          <p><strong>Propietario:</strong> propietario / owner123</p>
          <p><strong>Usuario:</strong> usuario / user123</p>
        </div>
      </div>
    </div>
  `,
  styles: [`
    .login-container {
      display: flex;
      justify-content: center;
      align-items: center;
      min-height: calc(100vh - 80px);
      padding: 20px;
    }
    .login-card {
      background: white;
      border-radius: 15px;
      padding: 40px;
      max-width: 450px;
      width: 100%;
      box-shadow: 0 10px 40px rgba(0, 0, 0, 0.2);
    }
    .test-users {
      margin-top: 30px;
      padding: 20px;
      background: #f8f9fa;
      border-radius: 8px;
      font-size: 14px;
    }
    .test-users h4 {
      margin-bottom: 10px;
      color: #667eea;
    }
    .test-users p {
      margin: 5px 0;
      color: #666;
    }
  `]
})
export class LoginComponent {
  credentials: LoginRequest = {
    username: '',
    password: ''
  };
  error = '';
  loading = false;

  constructor(
    private authService: AuthService,
    private router: Router
  ) {}

  onSubmit(): void {
    if (!this.credentials.username || !this.credentials.password) {
      this.error = 'Por favor complete todos los campos';
      return;
    }

    this.loading = true;
    this.error = '';

    this.authService.login(this.credentials).subscribe({
      next: (response) => {
        this.loading = false;
        this.router.navigate(['/maquinarias']);
      },
      error: (err) => {
        this.loading = false;
        this.error = 'Credenciales inválidas. Por favor intente nuevamente.';
      }
    });
  }
}

