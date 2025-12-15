import { TestBed } from '@angular/core/testing';
import { HttpClientTestingModule, HttpTestingController } from '@angular/common/http/testing';
import { ReservaService } from './reserva.service';
import { Reserva, ReservaRequest } from '../models/reserva.model';
import { ApiResponse } from '../models/auth.model';

describe('ReservaService', () => {
  let service: ReservaService;
  let httpMock: HttpTestingController;

  const mockReserva: Reserva = {
    id: 1,
    maquinariaId: 1,
    maquinariaNombre: 'Tractor Test',
    usuarioId: 1,
    usuarioUsername: 'testuser',
    fechaInicio: '2024-01-01',
    fechaFin: '2024-01-03',
    estadoReserva: 'PENDIENTE',
    montoTotal: 300000
  };

  const mockResponse: ApiResponse<Reserva[]> = {
    traceId: '123',
    code: '200',
    message: 'Success',
    data: [mockReserva]
  };

  beforeEach(() => {
    TestBed.configureTestingModule({
      imports: [HttpClientTestingModule],
      providers: [ReservaService]
    });
    service = TestBed.inject(ReservaService);
    httpMock = TestBed.inject(HttpTestingController);
  });

  afterEach(() => {
    httpMock.verify();
  });

  it('should be created', () => {
    expect(service).toBeTruthy();
  });

  it('should get user reservas', () => {
    service.obtenerMisReservas().subscribe(response => {
      expect(response.data.length).toBe(1);
      expect(response.data[0]).toEqual(mockReserva);
    });

    const req = httpMock.expectOne('http://localhost:8080/api/reservas/mis-reservas');
    expect(req.request.method).toBe('GET');
    req.flush(mockResponse);
  });

  it('should get reserva by id', () => {
    const singleResponse: ApiResponse<Reserva> = {
      traceId: '123',
      code: '200',
      message: 'Success',
      data: mockReserva
    };

    service.obtenerPorId(1).subscribe(response => {
      expect(response.data).toEqual(mockReserva);
    });

    const req = httpMock.expectOne('http://localhost:8080/api/reservas/1');
    expect(req.request.method).toBe('GET');
    req.flush(singleResponse);
  });

  it('should create reserva', () => {
    const request: ReservaRequest = {
      maquinariaId: 1,
      fechaInicio: '2024-01-01',
      fechaFin: '2024-01-03'
    };

    const createResponse: ApiResponse<Reserva> = {
      traceId: '123',
      code: '200',
      message: 'Created',
      data: mockReserva
    };

    service.crear(request).subscribe(response => {
      expect(response.data).toEqual(mockReserva);
    });

    const req = httpMock.expectOne('http://localhost:8080/api/reservas');
    expect(req.request.method).toBe('POST');
    req.flush(createResponse);
  });

  it('should update reserva estado', () => {
    const updateResponse: ApiResponse<Reserva> = {
      traceId: '123',
      code: '200',
      message: 'Updated',
      data: { ...mockReserva, estadoReserva: 'CONFIRMADA' }
    };

    service.actualizarEstado(1, 'CONFIRMADA').subscribe(response => {
      expect(response.data.estadoReserva).toBe('CONFIRMADA');
    });

    const req = httpMock.expectOne('http://localhost:8080/api/reservas/1/estado?estado=CONFIRMADA');
    expect(req.request.method).toBe('PATCH');
    req.flush(updateResponse);
  });

  it('should delete reserva', () => {
    const deleteResponse: ApiResponse<void> = {
      traceId: '123',
      code: '200',
      message: 'Deleted',
      data: undefined as any
    };

    service.eliminar(1).subscribe(response => {
      expect(response.message).toBe('Deleted');
    });

    const req = httpMock.expectOne('http://localhost:8080/api/reservas/1');
    expect(req.request.method).toBe('DELETE');
    req.flush(deleteResponse);
  });
});

