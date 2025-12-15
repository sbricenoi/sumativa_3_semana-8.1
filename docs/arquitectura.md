# Arquitectura del Sistema de Arriendo de Maquinaria Agrícola

## 1. Visión General

El sistema está diseñado con una arquitectura de tres capas, separando claramente las responsabilidades y facilitando el mantenimiento y escalabilidad.

## 2. Arquitectura General

```
┌─────────────────────────────────────────────────────┐
│                   FRONTEND                          │
│              Angular 17 + TypeScript                │
│  ┌──────────────────────────────────────────────┐  │
│  │  Components  │  Services  │  Models           │  │
│  │  ├─ Login    │  ├─ Auth   │  ├─ Maquinaria   │  │
│  │  ├─ Header   │  ├─ Maq.   │  ├─ Reserva      │  │
│  │  ├─ Maquina. │  └─ Reserva│  └─ Auth         │  │
│  │  └─ Reservas │            │                   │  │
│  └──────────────────────────────────────────────┘  │
└─────────────────────────────────────────────────────┘
                         │
                         │ HTTP/REST + JWT
                         │
┌─────────────────────────────────────────────────────┐
│                   BACKEND                           │
│              Spring Boot 3.1.5 + Java 17           │
│  ┌──────────────────────────────────────────────┐  │
│  │         Controllers (REST API)               │  │
│  │  ├─ AuthController                           │  │
│  │  ├─ MaquinariaController                     │  │
│  │  └─ ReservaController                        │  │
│  └──────────────────────────────────────────────┘  │
│  ┌──────────────────────────────────────────────┐  │
│  │         Services (Business Logic)            │  │
│  │  ├─ UsuarioService                           │  │
│  │  ├─ MaquinariaService                        │  │
│  │  └─ ReservaService                           │  │
│  └──────────────────────────────────────────────┘  │
│  ┌──────────────────────────────────────────────┐  │
│  │         Repositories (Data Access)           │  │
│  │  ├─ UsuarioRepository                        │  │
│  │  ├─ MaquinariaRepository                     │  │
│  │  └─ ReservaRepository                        │  │
│  └──────────────────────────────────────────────┘  │
│  ┌──────────────────────────────────────────────┐  │
│  │         Security Layer                       │  │
│  │  ├─ JwtUtil                                  │  │
│  │  ├─ JwtAuthenticationFilter                  │  │
│  │  ├─ UserDetailsServiceImpl                   │  │
│  │  └─ SecurityConfig                           │  │
│  └──────────────────────────────────────────────┘  │
└─────────────────────────────────────────────────────┘
                         │
                         │ JDBC
                         │
┌─────────────────────────────────────────────────────┐
│                  BASE DE DATOS                      │
│                    MySQL 8.0                        │
│  ┌──────────────────────────────────────────────┐  │
│  │  Tables:                                     │  │
│  │  ├─ usuarios                                 │  │
│  │  ├─ maquinarias                              │  │
│  │  └─ reservas                                 │  │
│  └──────────────────────────────────────────────┘  │
└─────────────────────────────────────────────────────┘
```

## 3. Capas del Backend

### 3.1 Capa de Presentación (Controllers)

**Responsabilidad:** Recibir peticiones HTTP, validar datos de entrada, delegar a los servicios y devolver respuestas.

**Componentes:**
- `AuthController`: Maneja la autenticación de usuarios
- `MaquinariaController`: CRUD de maquinaria
- `ReservaController`: CRUD de reservas
- `RecetasController`: Sirve el frontend en la ruta `/recetas`

**Características:**
- Validación con `@Valid` y Bean Validation
- Uso de DTOs para entrada y salida
- Manejo de autenticación con JWT
- Control de acceso basado en roles con `@PreAuthorize`

### 3.2 Capa de Negocio (Services)

**Responsabilidad:** Implementar la lógica de negocio, validaciones y orquestación de operaciones.

**Componentes:**
- `UsuarioService`: Gestión de usuarios, encriptación de contraseñas
- `MaquinariaService`: Lógica de negocio de maquinaria, conversión de DTOs
- `ReservaService`: Validación de fechas, cálculo de montos, gestión de disponibilidad

**Características:**
- Transaccionalidad con `@Transactional`
- Validaciones de negocio
- Manejo de excepciones personalizadas
- Cálculos y transformaciones de datos

### 3.3 Capa de Datos (Repositories)

**Responsabilidad:** Acceso a datos, consultas personalizadas.

**Componentes:**
- `UsuarioRepository`: Consultas de usuarios
- `MaquinariaRepository`: Consultas de maquinaria
- `ReservaRepository`: Consultas de reservas con validaciones de disponibilidad

**Características:**
- Extensión de `JpaRepository`
- Métodos de consulta derivados
- Consultas personalizadas con `@Query`
- Integración con Spring Data JPA

### 3.4 Capa de Seguridad (Security)

**Responsabilidad:** Autenticación, autorización, gestión de tokens JWT.

**Componentes:**
- `JwtUtil`: Generación y validación de tokens JWT
- `JwtAuthenticationFilter`: Interceptor para validar JWT en cada request
- `UserDetailsServiceImpl`: Carga de usuarios para autenticación
- `SecurityConfig`: Configuración de Spring Security

**Características:**
- Tokens JWT firmados con HS256
- Validación de tokens en cada request
- Control de acceso basado en roles
- Sesiones stateless
- CORS configurado

## 4. Arquitectura del Frontend

### 4.1 Estructura de Módulos

```
app/
├── components/          # Componentes standalone
│   ├── login/          # Autenticación
│   ├── header/         # Navegación
│   ├── maquinarias/    # Catálogo
│   └── reservas/       # Gestión de reservas
├── core/
│   ├── models/         # Interfaces TypeScript
│   ├── services/       # Servicios HTTP
│   └── interceptors/   # Interceptor JWT
├── app.component.ts    # Componente raíz
└── app.routes.ts       # Configuración de rutas
```

### 4.2 Servicios

**AuthService:**
- Login y logout
- Gestión de token en localStorage
- Observable para estado de autenticación
- Verificación de roles

**MaquinariaService:**
- Consulta de maquinarias
- Operaciones CRUD (para roles autorizados)

**ReservaService:**
- Consulta de reservas del usuario
- Creación de nuevas reservas
- Actualización de estado (para roles autorizados)

### 4.3 Interceptores

**AuthInterceptor:**
- Inyecta el token JWT en el header `Authorization` de todas las peticiones HTTP
- Formato: `Bearer {token}`

## 5. Modelo de Datos

### 5.1 Entidad Usuario

```java
@Entity
@Table(name = "usuarios")
class Usuario {
    Long id;
    String username;      // Único
    String password;      // Encriptado con BCrypt
    Rol rol;             // ADMIN, OWNER, USER
    String nombre;
    String email;
}
```

### 5.2 Entidad Maquinaria

```java
@Entity
@Table(name = "maquinarias")
class Maquinaria {
    Long id;
    String nombre;
    String descripcion;
    Estado estado;        // DISPONIBLE, RESERVADA, MANTENIMIENTO, NO_DISPONIBLE
    Usuario propietario;  // ManyToOne
    Double precioDiario;
    String categoria;
}
```

### 5.3 Entidad Reserva

```java
@Entity
@Table(name = "reservas")
class Reserva {
    Long id;
    Maquinaria maquinaria;    // ManyToOne
    Usuario usuario;          // ManyToOne
    LocalDate fechaInicio;
    LocalDate fechaFin;
    EstadoReserva estadoReserva; // PENDIENTE, CONFIRMADA, ACTIVA, COMPLETADA, CANCELADA
    Double montoTotal;
}
```

### 5.4 Relaciones

- **Usuario → Maquinaria:** Un usuario (propietario) puede tener varias maquinarias (1:N)
- **Usuario → Reserva:** Un usuario puede tener varias reservas (1:N)
- **Maquinaria → Reserva:** Una maquinaria puede tener varias reservas (1:N)

## 6. Flujo de Autenticación

```
1. Usuario ingresa credenciales en el frontend
   ↓
2. POST /api/auth/login con {username, password}
   ↓
3. Backend valida con Spring Security
   ↓
4. Se genera JWT con JwtUtil
   ↓
5. Se devuelve {token, username, rol}
   ↓
6. Frontend almacena token en localStorage
   ↓
7. Todas las peticiones incluyen: Authorization: Bearer {token}
   ↓
8. JwtAuthenticationFilter valida el token
   ↓
9. Si válido, se establece el contexto de seguridad
   ↓
10. El controlador ejecuta con el usuario autenticado
```

## 7. Flujo de Reserva

```
1. Usuario autenticado navega al catálogo
   ↓
2. Selecciona maquinaria y fechas
   ↓
3. POST /api/reservas con {maquinariaId, fechaInicio, fechaFin}
   ↓
4. Backend valida:
   - Fechas válidas
   - Maquinaria disponible
   - No existe reserva en el rango de fechas
   ↓
5. Se calcula el monto total
   ↓
6. Se crea la reserva con estado PENDIENTE
   ↓
7. Se devuelve la reserva creada
   ↓
8. Frontend muestra confirmación y redirige a "Mis Reservas"
```

## 8. Patrones de Diseño Utilizados

### 8.1 Backend

- **Repository Pattern:** Abstracción del acceso a datos
- **Service Layer Pattern:** Separación de lógica de negocio
- **DTO Pattern:** Transferencia de datos entre capas
- **Dependency Injection:** Inyección de dependencias con Spring
- **Builder Pattern:** Construcción de objetos complejos (UserDetails)
- **Filter Chain Pattern:** Cadena de filtros de seguridad

### 8.2 Frontend

- **Component Pattern:** Componentes reutilizables
- **Service Pattern:** Servicios singleton para lógica compartida
- **Observable Pattern:** RxJS para programación reactiva
- **Interceptor Pattern:** Interceptor HTTP para JWT
- **Guard Pattern:** Protección de rutas (implícito en el flujo)

## 9. Seguridad

### 9.1 Autenticación

- JWT (JSON Web Tokens) con algoritmo HS256
- Tokens con expiración de 24 horas
- Validación en cada request mediante filtro

### 9.2 Autorización

- Control basado en roles (RBAC)
- Anotaciones `@PreAuthorize` en controladores
- Rutas públicas y privadas configuradas en SecurityConfig

### 9.3 Protección de Datos

- Contraseñas encriptadas con BCrypt
- Validación de entrada con Bean Validation
- Manejo de excepciones con respuestas estandarizadas

### 9.4 CORS

- Configuración específica para orígenes permitidos
- Headers permitidos configurados
- Credenciales habilitadas

## 10. Testing

### 10.1 Backend

- **Tests Unitarios:** JUnit 5 + Mockito
- **Tests de Servicios:** Mockeo de repositorios
- **Tests de Controladores:** MockMvc con Spring Boot Test
- **Tests de Seguridad:** Validación de JWT y autenticación
- **Cobertura:** JaCoCo con objetivo del 90%

### 10.2 Frontend

- **Tests Unitarios:** Jasmine + Karma
- **Tests de Servicios:** HttpClientTestingModule
- **Tests de Componentes:** ComponentFixture + TestBed
- **Cobertura:** Karma Coverage con objetivo del 90%

## 11. Despliegue

### 11.1 Containerización

- **Backend:** Dockerfile multi-stage con Maven y JRE
- **Frontend:** Dockerfile multi-stage con Node y Nginx
- **Base de Datos:** Imagen oficial de MySQL 8.0

### 11.2 Orquestación

- Docker Compose para desarrollo y producción
- Redes internas para comunicación entre servicios
- Volúmenes para persistencia de datos
- Health checks para garantizar disponibilidad

### 11.3 Nginx como Reverse Proxy

- Sirve el frontend estático
- Proxy para peticiones al backend
- Configuración de rutas `/api/*` y `/recetas`

## 12. Escalabilidad y Mejoras Futuras

### 12.1 Posibles Mejoras

- Implementar caché con Redis
- Agregar búsqueda avanzada con Elasticsearch
- Implementar notificaciones en tiempo real con WebSockets
- Agregar sistema de pagos
- Implementar sistema de calificaciones
- Agregar panel de administración avanzado
- Implementar logs centralizados con ELK Stack

### 12.2 Escalabilidad Horizontal

- Backend stateless permite múltiples instancias
- Balanceador de carga (Nginx o HAProxy)
- Base de datos con replicación Master-Slave

## 13. Convenciones y Estándares

### 13.1 Backend

- Nombres de paquetes en minúsculas
- Nombres de clases en PascalCase
- Nombres de métodos y variables en camelCase
- DTOs terminados en Request/Response
- Uso de Lombok para reducir boilerplate

### 13.2 Frontend

- Componentes en kebab-case
- Servicios con sufijo `.service.ts`
- Modelos con sufijo `.model.ts`
- Interfaces en PascalCase
- Variables y métodos en camelCase

### 13.3 API REST

- Uso de verbos HTTP estándar (GET, POST, PUT, PATCH, DELETE)
- Rutas en plural (`/maquinarias`, `/reservas`)
- Versionado en la URL (`/api/v1/...`) - preparado para futuro
- Respuestas estandarizadas con traceId, code, message, data

## 14. Conclusión

Esta arquitectura proporciona:
- **Separación de responsabilidades** clara entre capas
- **Escalabilidad** horizontal y vertical
- **Mantenibilidad** mediante código limpio y patrones establecidos
- **Seguridad** robusta con JWT y control de acceso
- **Testabilidad** con alta cobertura de tests
- **Facilidad de despliegue** con Docker

