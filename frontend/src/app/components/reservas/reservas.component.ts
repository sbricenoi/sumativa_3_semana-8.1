import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { Router } from '@angular/router';
import { ReservaService } from '../../core/services/reserva.service';
import { AuthService } from '../../core/services/auth.service';
import { Reserva } from '../../core/models/reserva.model';

@Component({
  selector: 'app-reservas',
  standalone: true,
  imports: [CommonModule],
  template: `
    <div class="container">
      <h2 class="text-center" style="color: white; margin: 30px 0;">
        Mis Reservas
      </h2>

      <div *ngIf="mensaje" [class]="'alert ' + (mensajeTipo === 'success' ? 'alert-success' : 'alert-error')">
        {{ mensaje }}
      </div>

      <div *ngIf="loading" class="loading">Cargando reservas...</div>

      <div *ngIf="!loading && reservas.length === 0" class="card text-center">
        <p style="margin: 20px 0;">No tienes reservas aún.</p>
        <button (click)="irAMaquinarias()" class="btn btn-primary">
          Ver Maquinarias Disponibles
        </button>
      </div>

      <div *ngIf="!loading && reservas.length > 0" class="reservas-list">
        <div *ngFor="let reserva of reservas" class="card reserva-card">
          <div class="reserva-header">
            <h3>{{ reserva.maquinariaNombre }}</h3>
            <span [class]="'badge badge-' + reserva.estadoReserva.toLowerCase()">
              {{ reserva.estadoReserva }}
            </span>
          </div>

          <div class="reserva-info">
            <p><strong>Fecha Inicio:</strong> {{ reserva.fechaInicio | date:'dd/MM/yyyy' }}</p>
            <p><strong>Fecha Fin:</strong> {{ reserva.fechaFin | date:'dd/MM/yyyy' }}</p>
            <p class="monto"><strong>Monto Total:</strong> ${{ formatMonto(reserva.montoTotal) }}</p>
          </div>

          <div class="reserva-actions" *ngIf="reserva.estadoReserva === 'PENDIENTE'">
            <button (click)="cancelarReserva(reserva.id)" class="btn btn-danger">
              Cancelar Reserva
            </button>
          </div>
        </div>
      </div>
    </div>
  `,
  styles: [`
    .reservas-list {
      display: flex;
      flex-direction: column;
      gap: 20px;
    }
    .reserva-card {
      transition: transform 0.3s ease;
    }
    .reserva-card:hover {
      transform: translateX(5px);
    }
    .reserva-header {
      display: flex;
      justify-content: space-between;
      align-items: center;
      margin-bottom: 15px;
      padding-bottom: 15px;
      border-bottom: 2px solid #e2e8f0;
    }
    .reserva-header h3 {
      color: #667eea;
      margin: 0;
    }
    .badge {
      padding: 5px 10px;
      border-radius: 5px;
      font-size: 12px;
      font-weight: bold;
    }
    .badge-pendiente {
      background: #feebc8;
      color: #7c2d12;
    }
    .badge-confirmada {
      background: #bee3f8;
      color: #2c5282;
    }
    .badge-activa {
      background: #c6f6d5;
      color: #22543d;
    }
    .badge-completada {
      background: #e6fffa;
      color: #234e52;
    }
    .badge-cancelada {
      background: #fed7d7;
      color: #742a2a;
    }
    .reserva-info p {
      margin: 8px 0;
      color: #4a5568;
    }
    .monto {
      color: #48bb78;
      font-size: 18px;
      margin-top: 15px !important;
    }
    .reserva-actions {
      margin-top: 15px;
      padding-top: 15px;
      border-top: 1px solid #e2e8f0;
    }
  `]
})
export class ReservasComponent implements OnInit {
  reservas: Reserva[] = [];
  loading = false;
  mensaje = '';
  mensajeTipo: 'success' | 'error' = 'success';

  constructor(
    private reservaService: ReservaService,
    private authService: AuthService,
    private router: Router
  ) {}

  ngOnInit(): void {
    if (!this.authService.isAuthenticated()) {
      this.router.navigate(['/login']);
      return;
    }
    this.cargarReservas();
  }

  cargarReservas(): void {
    this.loading = true;
    this.reservaService.obtenerMisReservas().subscribe({
      next: (response) => {
        this.reservas = response.data;
        this.loading = false;
      },
      error: (err) => {
        this.loading = false;
        this.mostrarMensaje('Error al cargar reservas', 'error');
      }
    });
  }

  cancelarReserva(id: number): void {
    if (!confirm('¿Está seguro de cancelar esta reserva?')) {
      return;
    }

    this.reservaService.actualizarEstado(id, 'CANCELADA').subscribe({
      next: (response) => {
        this.mostrarMensaje('Reserva cancelada exitosamente', 'success');
        this.cargarReservas();
      },
      error: (err) => {
        this.mostrarMensaje('Error al cancelar reserva', 'error');
      }
    });
  }

  irAMaquinarias(): void {
    this.router.navigate(['/maquinarias']);
  }

  mostrarMensaje(msg: string, tipo: 'success' | 'error'): void {
    this.mensaje = msg;
    this.mensajeTipo = tipo;
    setTimeout(() => this.mensaje = '', 5000);
  }

  formatMonto(monto: number): string {
    return monto.toLocaleString('es-CL');
  }
}

