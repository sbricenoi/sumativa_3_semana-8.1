import { ComponentFixture, TestBed } from '@angular/core/testing';
import { HttpClientTestingModule } from '@angular/common/http/testing';
import { Router } from '@angular/router';
import { of, throwError } from 'rxjs';
import { LoginComponent } from './login.component';
import { AuthService } from '../../core/services/auth.service';
import { LoginResponse } from '../../core/models/auth.model';

describe('LoginComponent', () => {
  let component: LoginComponent;
  let fixture: ComponentFixture<LoginComponent>;
  let authService: jasmine.SpyObj<AuthService>;
  let router: jasmine.SpyObj<Router>;

  const mockLoginResponse: LoginResponse = {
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

  beforeEach(async () => {
    const authServiceSpy = jasmine.createSpyObj('AuthService', ['login']);
    const routerSpy = jasmine.createSpyObj('Router', ['navigate']);

    await TestBed.configureTestingModule({
      imports: [LoginComponent, HttpClientTestingModule],
      providers: [
        { provide: AuthService, useValue: authServiceSpy },
        { provide: Router, useValue: routerSpy }
      ]
    }).compileComponents();

    authService = TestBed.inject(AuthService) as jasmine.SpyObj<AuthService>;
    router = TestBed.inject(Router) as jasmine.SpyObj<Router>;
    fixture = TestBed.createComponent(LoginComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });

  it('should initialize with empty credentials', () => {
    expect(component.credentials.username).toBe('');
    expect(component.credentials.password).toBe('');
  });

  it('should show error if fields are empty', () => {
    component.onSubmit();
    expect(component.error).toBe('Por favor complete todos los campos');
  });

  it('should login successfully', () => {
    component.credentials = { username: 'testuser', password: 'password' };
    authService.login.and.returnValue(of(mockLoginResponse));

    component.onSubmit();

    expect(authService.login).toHaveBeenCalledWith(component.credentials);
    expect(router.navigate).toHaveBeenCalledWith(['/maquinarias']);
    expect(component.loading).toBeFalse();
  });

  it('should show error on login failure', () => {
    component.credentials = { username: 'testuser', password: 'wrong' };
    authService.login.and.returnValue(throwError(() => new Error('Invalid credentials')));

    component.onSubmit();

    expect(component.error).toBe('Credenciales inválidas. Por favor intente nuevamente.');
    expect(component.loading).toBeFalse();
  });

  it('should set loading to true during login', () => {
    component.credentials = { username: 'testuser', password: 'password' };
    authService.login.and.returnValue(of(mockLoginResponse));

    component.loading = false;
    component.onSubmit();

    expect(component.loading).toBeTrue();
  });
});

