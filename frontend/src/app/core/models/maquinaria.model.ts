export interface Maquinaria {
  id: number;
  nombre: string;
  descripcion: string;
  estado: string;
  propietarioId: number;
  propietarioNombre: string;
  precioDiario: number;
  categoria: string;
}

export interface MaquinariaRequest {
  nombre: string;
  descripcion: string;
  estado: string;
  propietarioId: number;
  precioDiario: number;
  categoria: string;
}

