export interface Reserva {
  id: number;
  maquinariaId: number;
  maquinariaNombre: string;
  usuarioId: number;
  usuarioUsername: string;
  fechaInicio: string;
  fechaFin: string;
  estadoReserva: string;
  montoTotal: number;
}

export interface ReservaRequest {
  maquinariaId: number;
  fechaInicio: string;
  fechaFin: string;
}

