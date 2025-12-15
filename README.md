# Sistema de Arriendo de Maquinaria Agrícola

Sistema web completo para la gestión de arriendo de maquinaria agrícola, desarrollado con Spring Boot y Angular.

## 📋 Descripción del Proyecto

Aplicación web funcional que permite gestionar el arriendo de maquinaria agrícola, con autenticación segura mediante JWT, gestión de usuarios, catálogo de maquinaria y sistema de reservas.

## 🚀 Tecnologías Utilizadas

### Backend
- Java 17
- Spring Boot 3.1.5
- Spring Security
- Spring Data JPA
- JWT (JSON Web Tokens)
- MySQL 8.0
- Maven
- JUnit 5 & Mockito
- JaCoCo (Cobertura de código)

### Frontend
- Angular 17
- TypeScript
- RxJS
- Jasmine & Karma (Testing)

### DevOps
- Docker
- Docker Compose
- Nginx

## 📁 Estructura del Proyecto

```
sumativa_3_semana 8/
├── backend/                    # Backend Spring Boot
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/
│   │   │   │   └── com/duoc/maquinaria/
│   │   │   │       ├── config/         # Configuraciones
│   │   │   │       ├── controller/     # Controladores REST
│   │   │   │       ├── dto/            # Data Transfer Objects
│   │   │   │       ├── exception/      # Manejo de excepciones
│   │   │   │       ├── model/          # Entidades JPA
│   │   │   │       ├── repository/     # Repositorios
│   │   │   │       ├── security/       # Configuración de seguridad
│   │   │   │       └── service/        # Servicios de negocio
│   │   │   └── resources/
│   │   │       └── application.properties
│   │   └── test/                       # Tests unitarios
│   ├── Dockerfile
│   └── pom.xml
├── frontend/                   # Frontend Angular
│   ├── src/
│   │   ├── app/
│   │   │   ├── components/     # Componentes
│   │   │   ├── core/
│   │   │   │   ├── models/     # Modelos de datos
│   │   │   │   ├── services/   # Servicios
│   │   │   │   └── interceptors/ # Interceptores HTTP
│   │   │   ├── app.component.ts
│   │   │   └── app.routes.ts
│   │   ├── environments/
│   │   └── index.html
│   ├── Dockerfile
│   ├── nginx.conf
│   ├── package.json
│   └── karma.conf.js
├── docs/                       # Documentación
│   ├── arquitectura.md
│   ├── informe_cobertura.md
│   └── guion_video.md
├── docker-compose.yml
└── README.md
```

## 🔧 Requisitos Previos

- Java 17 o superior
- Node.js 20 o superior
- Docker y Docker Compose
- Maven 3.9 o superior (si no se usa Docker)

## 🏃 Ejecución Local

### Opción 1: Con Docker Compose (Recomendado)

```bash
# Clonar o descargar el proyecto
cd sumativa_3_semana 8

# Construir y ejecutar todos los servicios
docker-compose up --build

# Acceder a la aplicación
# Frontend: http://localhost/recetas
# Backend API: http://localhost:8080/api
```

### Opción 2: Ejecución Manual

#### Backend

```bash
cd backend

# Iniciar MySQL (manual o con Docker)
docker run --name mysql-maquinaria -e MYSQL_ROOT_PASSWORD=rootpassword -e MYSQL_DATABASE=maquinaria_db -p 3306:3306 -d mysql:8.0

# Compilar y ejecutar
mvn clean install
mvn spring-boot:run

# El backend estará disponible en http://localhost:8080
```

#### Frontend

```bash
cd frontend

# Instalar dependencias
npm install

# Ejecutar en modo desarrollo
npm start

# El frontend estará disponible en http://localhost:4200
```

## 👥 Usuarios de Prueba

El sistema incluye 3 usuarios pre-configurados:

| Usuario | Contraseña | Rol | Permisos |
|---------|-----------|-----|----------|
| admin | admin123 | ADMIN | Acceso total al sistema |
| propietario | owner123 | OWNER | Gestión de maquinarias y reservas |
| usuario | user123 | USER | Visualización y creación de reservas |

## 📡 Endpoints Principales

### Autenticación
- `POST /api/auth/login` - Login de usuario

### Maquinarias
- `GET /api/maquinarias` - Listar todas las maquinarias (público)
- `GET /api/maquinarias/{id}` - Obtener maquinaria por ID (público)
- `GET /api/maquinarias/disponibles` - Listar maquinarias disponibles (público)
- `POST /api/maquinarias` - Crear maquinaria (requiere rol ADMIN u OWNER)
- `PUT /api/maquinarias/{id}` - Actualizar maquinaria (requiere rol ADMIN u OWNER)
- `DELETE /api/maquinarias/{id}` - Eliminar maquinaria (requiere rol ADMIN u OWNER)

### Reservas
- `GET /api/reservas/mis-reservas` - Obtener reservas del usuario autenticado
- `GET /api/reservas/{id}` - Obtener reserva por ID
- `POST /api/reservas` - Crear nueva reserva (requiere autenticación)
- `PATCH /api/reservas/{id}/estado` - Actualizar estado de reserva (requiere rol ADMIN u OWNER)
- `DELETE /api/reservas/{id}` - Eliminar reserva (requiere rol ADMIN u OWNER)

## 🧪 Ejecución de Tests

### Backend (JUnit + JaCoCo)

```bash
cd backend

# Ejecutar tests y generar reporte de cobertura
mvn clean test

# Ver reporte HTML
open target/site/jacoco/index.html
```

**Cobertura Objetivo:** ≥ 90%

### Frontend (Jasmine + Karma)

```bash
cd frontend

# Ejecutar tests con cobertura
npm test

# Ejecutar tests en modo CI
npm run test:ci

# Ver reporte HTML
open coverage/arriendo-maquinaria-frontend/index.html
```

**Cobertura Objetivo:** ≥ 90%

## 🐳 Despliegue en VM Pública

### Paso 1: Preparar la VM

```bash
# Conectarse a la VM
ssh usuario@IP_PUBLICA

# Instalar Docker y Docker Compose
sudo apt update
sudo apt install -y docker.io docker-compose
sudo usermod -aG docker $USER
```

### Paso 2: Transferir el Proyecto

```bash
# Desde la máquina local
scp -r "sumativa_3_semana 8" usuario@IP_PUBLICA:/home/usuario/
```

### Paso 3: Ejecutar con Docker Compose

```bash
# En la VM
cd "sumativa_3_semana 8"
docker-compose up -d

# Verificar que los contenedores están corriendo
docker-compose ps
```

### Paso 4: Configurar Firewall

```bash
# Abrir puertos necesarios
sudo ufw allow 80/tcp
sudo ufw allow 8080/tcp
sudo ufw enable
```

### Paso 5: Acceder a la Aplicación

```
http://IP_PUBLICA/recetas
```

## 🔒 Seguridad

- **Autenticación:** JWT con tokens firmados
- **Autorización:** Control basado en roles (RBAC)
- **Passwords:** Encriptación con BCrypt
- **CORS:** Configurado para orígenes específicos
- **Session Management:** Stateless con JWT

## 📊 Modelo de Datos

### Entidades Principales

1. **Usuario**
   - id, username, password, rol, nombre, email

2. **Maquinaria**
   - id, nombre, descripción, estado, propietario, precioDiario, categoría

3. **Reserva**
   - id, maquinaria, usuario, fechaInicio, fechaFin, estadoReserva, montoTotal

### Relaciones
- Usuario (1) ←→ (N) Maquinaria (como propietario)
- Usuario (1) ←→ (N) Reserva
- Maquinaria (1) ←→ (N) Reserva

## 📝 Documentación Adicional

- [Arquitectura del Sistema](docs/arquitectura.md)
- [Informe de Cobertura de Tests](docs/informe_cobertura.md)
- [Guion para Video Explicativo](docs/guion_video.md)

## 🛠️ Solución de Problemas

### El backend no se conecta a MySQL

```bash
# Verificar que MySQL esté corriendo
docker ps | grep mysql

# Ver logs del backend
docker logs maquinaria-backend
```

### El frontend no puede acceder al backend

1. Verificar que el backend esté corriendo en el puerto 8080
2. Revisar la configuración de CORS en `SecurityConfig.java`
3. Verificar la URL del API en `environment.ts`

### Tests fallan

```bash
# Backend: Limpiar y recompilar
mvn clean install

# Frontend: Reinstalar dependencias
rm -rf node_modules package-lock.json
npm install
```

## 🤝 Contribuciones

Proyecto académico desarrollado para la asignatura de Seguridad y Calidad en el Desarrollo de Software.

## 📄 Licencia

Este proyecto es de uso académico y educativo.

## 👨‍💻 Autor

Proyecto desarrollado como sumativa para DUOC UC.

## 📞 Contacto

Para consultas sobre el proyecto, contactar a través de los canales oficiales de DUOC UC.

