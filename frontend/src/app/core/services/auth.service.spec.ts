import { TestBed } from '@angular/core/testing';
import { HttpClientTestingModule, HttpTestingController } from '@angular/common/http/testing';
import { AuthService } from './auth.service';
import { LoginRequest, LoginResponse } from '../models/auth.model';

describe('AuthService', () => {
  let service: AuthService;
  let httpMock: HttpTestingController;

  beforeEach(() => {
    TestBed.configureTestingModule({
      imports: [HttpClientTestingModule],
      providers: [AuthService]
    });
    service = TestBed.inject(AuthService);
    httpMock = TestBed.inject(HttpTestingController);
    localStorage.clear();
  });

  afterEach(() => {
    httpMock.verify();
    localStorage.clear();
  });

  it('should be created', () => {
    expect(service).toBeTruthy();
  });

  it('should login successfully', () => {
    const mockRequest: LoginRequest = { username: 'testuser', password: 'password' };
    const mockResponse: LoginResponse = {
      traceId: '123',
      code: '200',
      message: 'Success',
      data: {
        token: 'test-token',
        tipo: 'Bearer',
        username: 'testuser',
        rol: 'USER'
      }
    };

    service.login(mockRequest).subscribe(response => {
      expect(response).toEqual(mockResponse);
      expect(localStorage.getItem('auth_token')).toBe('test-token');
      expect(localStorage.getItem('username')).toBe('testuser');
      expect(localStorage.getItem('rol')).toBe('USER');
    });

    const req = httpMock.expectOne('http://localhost:8080/api/auth/login');
    expect(req.request.method).toBe('POST');
    req.flush(mockResponse);
  });

  it('should logout', () => {
    localStorage.setItem('auth_token', 'test-token');
    localStorage.setItem('username', 'testuser');
    localStorage.setItem('rol', 'USER');

    service.logout();

    expect(localStorage.getItem('auth_token')).toBeNull();
    expect(localStorage.getItem('username')).toBeNull();
    expect(localStorage.getItem('rol')).toBeNull();
  });

  it('should get token', () => {
    localStorage.setItem('auth_token', 'test-token');
    expect(service.getToken()).toBe('test-token');
  });

  it('should get username', () => {
    localStorage.setItem('username', 'testuser');
    expect(service.getUsername()).toBe('testuser');
  });

  it('should get rol', () => {
    localStorage.setItem('rol', 'USER');
    expect(service.getRol()).toBe('USER');
  });

  it('should check if authenticated', () => {
    expect(service.isAuthenticated()).toBeFalse();
    localStorage.setItem('auth_token', 'test-token');
    expect(service.isAuthenticated()).toBeTrue();
  });

  it('should check if has specific role', () => {
    localStorage.setItem('rol', 'ADMIN');
    expect(service.hasRole('ADMIN')).toBeTrue();
    expect(service.hasRole('USER')).toBeFalse();
  });

  it('should check if has any role from list', () => {
    localStorage.setItem('rol', 'ADMIN');
    expect(service.hasAnyRole(['ADMIN', 'USER'])).toBeTrue();
    expect(service.hasAnyRole(['OWNER', 'USER'])).toBeFalse();
  });
});

