import { TestBed } from '@angular/core/testing';
import { HttpClientTestingModule, HttpTestingController } from '@angular/common/http/testing';
import { MaquinariaService } from './maquinaria.service';
import { Maquinaria, MaquinariaRequest } from '../models/maquinaria.model';
import { ApiResponse } from '../models/auth.model';

describe('MaquinariaService', () => {
  let service: MaquinariaService;
  let httpMock: HttpTestingController;

  const mockMaquinaria: Maquinaria = {
    id: 1,
    nombre: 'Tractor Test',
    descripcion: 'Test',
    estado: 'DISPONIBLE',
    propietarioId: 1,
    propietarioNombre: 'Owner',
    precioDiario: 100000,
    categoria: 'Tractores'
  };

  const mockResponse: ApiResponse<Maquinaria[]> = {
    traceId: '123',
    code: '200',
    message: 'Success',
    data: [mockMaquinaria]
  };

  beforeEach(() => {
    TestBed.configureTestingModule({
      imports: [HttpClientTestingModule],
      providers: [MaquinariaService]
    });
    service = TestBed.inject(MaquinariaService);
    httpMock = TestBed.inject(HttpTestingController);
  });

  afterEach(() => {
    httpMock.verify();
  });

  it('should be created', () => {
    expect(service).toBeTruthy();
  });

  it('should get all maquinarias', () => {
    service.obtenerTodas().subscribe(response => {
      expect(response.data.length).toBe(1);
      expect(response.data[0]).toEqual(mockMaquinaria);
    });

    const req = httpMock.expectOne('http://localhost:8080/api/maquinarias');
    expect(req.request.method).toBe('GET');
    req.flush(mockResponse);
  });

  it('should get maquinaria by id', () => {
    const singleResponse: ApiResponse<Maquinaria> = {
      traceId: '123',
      code: '200',
      message: 'Success',
      data: mockMaquinaria
    };

    service.obtenerPorId(1).subscribe(response => {
      expect(response.data).toEqual(mockMaquinaria);
    });

    const req = httpMock.expectOne('http://localhost:8080/api/maquinarias/1');
    expect(req.request.method).toBe('GET');
    req.flush(singleResponse);
  });

  it('should get available maquinarias', () => {
    service.obtenerDisponibles().subscribe(response => {
      expect(response.data.length).toBe(1);
      expect(response.data[0].estado).toBe('DISPONIBLE');
    });

    const req = httpMock.expectOne('http://localhost:8080/api/maquinarias/disponibles');
    expect(req.request.method).toBe('GET');
    req.flush(mockResponse);
  });

  it('should create maquinaria', () => {
    const request: MaquinariaRequest = {
      nombre: 'Nueva Maquinaria',
      descripcion: 'Test',
      estado: 'DISPONIBLE',
      propietarioId: 1,
      precioDiario: 100000,
      categoria: 'Tractores'
    };

    const createResponse: ApiResponse<Maquinaria> = {
      traceId: '123',
      code: '200',
      message: 'Created',
      data: mockMaquinaria
    };

    service.crear(request).subscribe(response => {
      expect(response.data).toEqual(mockMaquinaria);
    });

    const req = httpMock.expectOne('http://localhost:8080/api/maquinarias');
    expect(req.request.method).toBe('POST');
    req.flush(createResponse);
  });

  it('should update maquinaria', () => {
    const request: MaquinariaRequest = {
      nombre: 'Maquinaria Actualizada',
      descripcion: 'Test',
      estado: 'DISPONIBLE',
      propietarioId: 1,
      precioDiario: 120000,
      categoria: 'Tractores'
    };

    const updateResponse: ApiResponse<Maquinaria> = {
      traceId: '123',
      code: '200',
      message: 'Updated',
      data: mockMaquinaria
    };

    service.actualizar(1, request).subscribe(response => {
      expect(response.data).toEqual(mockMaquinaria);
    });

    const req = httpMock.expectOne('http://localhost:8080/api/maquinarias/1');
    expect(req.request.method).toBe('PUT');
    req.flush(updateResponse);
  });

  it('should delete maquinaria', () => {
    const deleteResponse: ApiResponse<void> = {
      traceId: '123',
      code: '200',
      message: 'Deleted',
      data: undefined as any
    };

    service.eliminar(1).subscribe(response => {
      expect(response.message).toBe('Deleted');
    });

    const req = httpMock.expectOne('http://localhost:8080/api/maquinarias/1');
    expect(req.request.method).toBe('DELETE');
    req.flush(deleteResponse);
  });
});

