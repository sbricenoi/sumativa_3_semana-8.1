import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Maquinaria, MaquinariaRequest } from '../models/maquinaria.model';
import { ApiResponse } from '../models/auth.model';
import { environment } from '../../../environments/environment';

@Injectable({
  providedIn: 'root'
})
export class MaquinariaService {
  private apiUrl = `${environment.apiUrl}/maquinarias`;

  constructor(private http: HttpClient) {}

  obtenerTodas(): Observable<ApiResponse<Maquinaria[]>> {
    return this.http.get<ApiResponse<Maquinaria[]>>(this.apiUrl);
  }

  obtenerPorId(id: number): Observable<ApiResponse<Maquinaria>> {
    return this.http.get<ApiResponse<Maquinaria>>(`${this.apiUrl}/${id}`);
  }

  obtenerDisponibles(): Observable<ApiResponse<Maquinaria[]>> {
    return this.http.get<ApiResponse<Maquinaria[]>>(`${this.apiUrl}/disponibles`);
  }

  crear(maquinaria: MaquinariaRequest): Observable<ApiResponse<Maquinaria>> {
    return this.http.post<ApiResponse<Maquinaria>>(this.apiUrl, maquinaria);
  }

  actualizar(id: number, maquinaria: MaquinariaRequest): Observable<ApiResponse<Maquinaria>> {
    return this.http.put<ApiResponse<Maquinaria>>(`${this.apiUrl}/${id}`, maquinaria);
  }

  eliminar(id: number): Observable<ApiResponse<void>> {
    return this.http.delete<ApiResponse<void>>(`${this.apiUrl}/${id}`);
  }
}

