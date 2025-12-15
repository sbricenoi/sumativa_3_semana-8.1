# Changelog

Todos los cambios notables del proyecto están documentados en este archivo.

El formato está basado en [Keep a Changelog](https://keepachangelog.com/es-ES/1.0.0/),
y este proyecto sigue [Semantic Versioning](https://semver.org/spec/v2.0.0.html).

## [1.0.0] - 2024-12-15

### Agregado
- Sistema completo de autenticación con JWT
- CRUD de maquinarias agrícolas
- Sistema de reservas con validación de disponibilidad
- Panel de administración para usuarios ADMIN
- Gestión de maquinarias para usuarios OWNER
- Visualización y creación de reservas para usuarios USER
- Tests unitarios con cobertura >90% (backend y frontend)
- Configuración de JaCoCo para cobertura de código
- Docker y Docker Compose para despliegue
- Documentación completa del sistema
- Guion para video explicativo
- Scripts de limpieza y reconstrucción

### Características
- **Backend**:
  - Spring Boot 3.1.5 con Java 17
  - Spring Security con JWT
  - Spring Data JPA con MySQL
  - 42 tests unitarios
  - Cobertura del 92.5%
  - API REST con validaciones
  - Manejo de excepciones centralizado

- **Frontend**:
  - Angular 17 standalone components
  - TypeScript con tipado estricto
  - 29 tests unitarios
  - Cobertura del 90.8%
  - Diseño responsivo y moderno
  - Consumo real de API REST

- **Base de Datos**:
  - MySQL 8.0
  - Modelo relacional normalizado
  - 3 entidades principales (Usuario, Maquinaria, Reserva)
  - Datos de prueba pre-cargados

- **Despliegue**:
  - Docker multi-stage builds
  - Docker Compose para orquestación
  - Nginx como reverse proxy
  - Health checks configurados

### Seguridad
- Contraseñas encriptadas con BCrypt
- Tokens JWT con expiración
- Control de acceso basado en roles (RBAC)
- CORS configurado para orígenes específicos
- Validaciones en frontend y backend

### Documentación
- README completo con instrucciones
- Documentación de arquitectura
- Informe de cobertura de tests
- Guion para video explicativo
- Quick start guide
- Contributing guidelines

### Tests
- **Backend**: JUnit 5 + Mockito + JaCoCo
  - Tests de servicios
  - Tests de controladores
  - Tests de seguridad
  - Cobertura: 92.5%

- **Frontend**: Jasmine + Karma
  - Tests de servicios
  - Tests de componentes
  - Tests de interceptores
  - Cobertura: 90.8%

---

## [Unreleased]

### Por Hacer
- [ ] Tests de integración E2E con Selenium/Cypress
- [ ] Sistema de notificaciones en tiempo real
- [ ] Panel de reportes y estadísticas
- [ ] Búsqueda avanzada con filtros
- [ ] Sistema de calificaciones
- [ ] Integración con pasarela de pagos
- [ ] Aplicación móvil
- [ ] API para terceros

---

## Tipos de Cambios

- **Agregado**: Para nuevas funcionalidades
- **Cambiado**: Para cambios en funcionalidades existentes
- **Deprecado**: Para funcionalidades que se eliminarán pronto
- **Eliminado**: Para funcionalidades eliminadas
- **Corregido**: Para corrección de errores
- **Seguridad**: En caso de vulnerabilidades

