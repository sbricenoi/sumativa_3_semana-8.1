import { Component, OnInit } from '@angular/core';
import { CommonModule, DecimalPipe } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { Router } from '@angular/router';
import { MaquinariaService } from '../../core/services/maquinaria.service';
import { ReservaService } from '../../core/services/reserva.service';
import { AuthService } from '../../core/services/auth.service';
import { Maquinaria } from '../../core/models/maquinaria.model';
import { ReservaRequest } from '../../core/models/reserva.model';

@Component({
  selector: 'app-maquinarias',
  standalone: true,
  imports: [CommonModule, FormsModule],
  template: `
    <div class="container">
      <h2 class="text-center" style="color: white; margin: 30px 0;">
        Catálogo de Maquinaria Agrícola
      </h2>

      <div *ngIf="!isAuthenticated" class="alert alert-info">
        Debes <a routerLink="/login" style="color: #2c5282; font-weight: bold;">iniciar sesión</a> para realizar reservas.
      </div>

      <div *ngIf="mensaje" [class]="'alert ' + (mensajeTipo === 'success' ? 'alert-success' : 'alert-error')">
        {{ mensaje }}
      </div>

      <div *ngIf="loading" class="loading">Cargando maquinarias...</div>

      <div *ngIf="!loading" class="grid">
        <div *ngFor="let maquinaria of maquinarias" class="card maquinaria-card">
          <div class="maquinaria-header">
            <h3>{{ maquinaria.nombre }}</h3>
            <span [class]="'badge badge-' + maquinaria.estado.toLowerCase()">
              {{ maquinaria.estado }}
            </span>
          </div>
          
          <p class="descripcion">{{ maquinaria.descripcion }}</p>
          
          <div class="maquinaria-info">
            <p><strong>Categoría:</strong> {{ maquinaria.categoria }}</p>
            <p><strong>Propietario:</strong> {{ maquinaria.propietarioNombre }}</p>
            <p class="precio"><strong>Precio:</strong> ${{ formatPrecio(maquinaria.precioDiario) }} / día</p>
          </div>

          <div *ngIf="isAuthenticated && maquinaria.estado === 'DISPONIBLE'" class="reserva-form">
            <div class="form-group">
              <label>Fecha Inicio</label>
              <input 
                type="date" 
                class="form-control"
                [(ngModel)]="reservas[maquinaria.id].fechaInicio"
                [min]="today">
            </div>
            <div class="form-group">
              <label>Fecha Fin</label>
              <input 
                type="date" 
                class="form-control"
                [(ngModel)]="reservas[maquinaria.id].fechaFin"
                [min]="reservas[maquinaria.id].fechaInicio || today">
            </div>
            <button 
              (click)="reservar(maquinaria.id)" 
              class="btn btn-success" 
              style="width: 100%;">
              Reservar
            </button>
          </div>
        </div>
      </div>
    </div>
  `,
  styles: [`
    .maquinaria-card {
      transition: transform 0.3s ease;
    }
    .maquinaria-card:hover {
      transform: translateY(-5px);
    }
    .maquinaria-header {
      display: flex;
      justify-content: space-between;
      align-items: center;
      margin-bottom: 15px;
    }
    .maquinaria-header h3 {
      color: #667eea;
      margin: 0;
    }
    .badge {
      padding: 5px 10px;
      border-radius: 5px;
      font-size: 12px;
      font-weight: bold;
    }
    .badge-disponible {
      background: #c6f6d5;
      color: #22543d;
    }
    .badge-reservada {
      background: #fed7d7;
      color: #742a2a;
    }
    .badge-mantenimiento {
      background: #feebc8;
      color: #7c2d12;
    }
    .descripcion {
      color: #666;
      margin-bottom: 15px;
      min-height: 40px;
    }
    .maquinaria-info {
      border-top: 1px solid #e2e8f0;
      padding-top: 15px;
      margin-bottom: 15px;
    }
    .maquinaria-info p {
      margin: 5px 0;
      color: #4a5568;
    }
    .precio {
      color: #48bb78;
      font-size: 18px;
      margin-top: 10px !important;
    }
    .reserva-form {
      border-top: 1px solid #e2e8f0;
      padding-top: 15px;
    }
  `]
})
export class MaquinariasComponent implements OnInit {
  maquinarias: Maquinaria[] = [];
  reservas: { [key: number]: ReservaRequest } = {};
  loading = false;
  mensaje = '';
  mensajeTipo: 'success' | 'error' = 'success';
  today: string;
  isAuthenticated = false;

  constructor(
    private maquinariaService: MaquinariaService,
    private reservaService: ReservaService,
    private authService: AuthService,
    private router: Router
  ) {
    const now = new Date();
    this.today = now.toISOString().split('T')[0];
  }

  ngOnInit(): void {
    this.isAuthenticated = this.authService.isAuthenticated();
    this.cargarMaquinarias();
  }

  cargarMaquinarias(): void {
    this.loading = true;
    this.maquinariaService.obtenerTodas().subscribe({
      next: (response) => {
        this.maquinarias = response.data;
        this.inicializarReservas();
        this.loading = false;
      },
      error: (err) => {
        this.loading = false;
        this.mostrarMensaje('Error al cargar maquinarias', 'error');
      }
    });
  }

  inicializarReservas(): void {
    this.maquinarias.forEach(maq => {
      this.reservas[maq.id] = {
        maquinariaId: maq.id,
        fechaInicio: '',
        fechaFin: ''
      };
    });
  }

  reservar(maquinariaId: number): void {
    const reserva = this.reservas[maquinariaId];
    
    if (!reserva.fechaInicio || !reserva.fechaFin) {
      this.mostrarMensaje('Por favor seleccione las fechas', 'error');
      return;
    }

    this.reservaService.crear(reserva).subscribe({
      next: (response) => {
        this.mostrarMensaje('Reserva creada exitosamente', 'success');
        this.cargarMaquinarias();
        setTimeout(() => this.router.navigate(['/reservas']), 2000);
      },
      error: (err) => {
        this.mostrarMensaje(err.error?.message || 'Error al crear reserva', 'error');
      }
    });
  }

  mostrarMensaje(msg: string, tipo: 'success' | 'error'): void {
    this.mensaje = msg;
    this.mensajeTipo = tipo;
    setTimeout(() => this.mensaje = '', 5000);
  }

  formatPrecio(precio: number): string {
    return precio.toLocaleString('es-CL');
  }
}

