import { ComponentFixture, TestBed } from '@angular/core/testing';
import { Router } from '@angular/router';
import { BehaviorSubject } from 'rxjs';
import { HeaderComponent } from './header.component';
import { AuthService } from '../../core/services/auth.service';

describe('HeaderComponent', () => {
  let component: HeaderComponent;
  let fixture: ComponentFixture<HeaderComponent>;
  let authService: jasmine.SpyObj<AuthService>;
  let router: jasmine.SpyObj<Router>;
  let isAuthenticatedSubject: BehaviorSubject<boolean>;

  beforeEach(async () => {
    isAuthenticatedSubject = new BehaviorSubject<boolean>(false);
    const authServiceSpy = jasmine.createSpyObj('AuthService', 
      ['logout', 'getUsername'], 
      { isAuthenticated$: isAuthenticatedSubject.asObservable() }
    );
    const routerSpy = jasmine.createSpyObj('Router', ['navigate']);

    await TestBed.configureTestingModule({
      imports: [HeaderComponent],
      providers: [
        { provide: AuthService, useValue: authServiceSpy },
        { provide: Router, useValue: routerSpy }
      ]
    }).compileComponents();

    authService = TestBed.inject(AuthService) as jasmine.SpyObj<AuthService>;
    router = TestBed.inject(Router) as jasmine.SpyObj<Router>;
    fixture = TestBed.createComponent(HeaderComponent);
    component = fixture.componentInstance;
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });

  it('should initialize as not authenticated', () => {
    fixture.detectChanges();
    expect(component.isAuthenticated).toBeFalse();
  });

  it('should update when user authenticates', () => {
    authService.getUsername.and.returnValue('testuser');
    fixture.detectChanges();
    
    isAuthenticatedSubject.next(true);
    
    expect(component.isAuthenticated).toBeTrue();
    expect(component.username).toBe('testuser');
  });

  it('should logout and navigate to login', () => {
    component.logout();
    
    expect(authService.logout).toHaveBeenCalled();
    expect(router.navigate).toHaveBeenCalledWith(['/login']);
  });

  it('should display username when authenticated', () => {
    authService.getUsername.and.returnValue('testuser');
    isAuthenticatedSubject.next(true);
    fixture.detectChanges();
    
    const compiled = fixture.nativeElement;
    expect(compiled.querySelector('.user-info')?.textContent).toContain('testuser');
  });
});

