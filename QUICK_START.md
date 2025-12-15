# Quick Start - Inicio Rápido

## ⚡ OPCIÓN RECOMENDADA: Script de Limpieza y Build

**Si es la primera vez o tienes errores:**

```bash
# 1. Dar permisos al script
chmod +x LIMPIEZA_COMPLETA.sh

# 2. Ejecutar (espera 10-12 minutos)
./LIMPIEZA_COMPLETA.sh

# 3. Abrir navegador cuando veas "Started"
# Frontend: http://localhost/recetas
# Backend API: http://localhost:8080/api
```

## Opción 2: Docker Compose Normal

**Solo si ya funcionó antes:**

```bash
# 1. Navegar al directorio del proyecto
cd "sumativa_3_semana 8"

# 2. Construir y ejecutar todos los servicios
docker-compose up --build

# 3. Esperar a que todos los servicios estén listos (2-3 minutos)
# Verás mensajes indicando que cada servicio está listo

# 4. Abrir el navegador
# Frontend: http://localhost/recetas
# Backend API: http://localhost:8080/api
```

### Detener los servicios

```bash
# En la misma terminal, presionar Ctrl+C y luego:
docker-compose down
```

---

## Opción 2: Ejecución Manual (Para desarrollo)

### Prerrequisitos
- Java 17
- Maven 3.9+
- Node.js 20+
- MySQL 8.0

### Paso 1: Iniciar MySQL

```bash
# Opción A: Con Docker
docker run --name mysql-maquinaria \
  -e MYSQL_ROOT_PASSWORD=rootpassword \
  -e MYSQL_DATABASE=maquinaria_db \
  -p 3306:3306 \
  -d mysql:8.0

# Opción B: MySQL local
# Crear base de datos: maquinaria_db
# Usuario: root
# Password: rootpassword
```

### Paso 2: Ejecutar Backend

```bash
# Navegar al backend
cd backend

# Compilar y ejecutar
mvn clean install
mvn spring-boot:run

# El backend estará en http://localhost:8080
# Verás el mensaje: "Started MaquinariaApplication"
```

### Paso 3: Ejecutar Frontend (nueva terminal)

```bash
# Navegar al frontend
cd frontend

# Instalar dependencias (solo primera vez)
npm install

# Ejecutar en modo desarrollo
npm start

# El frontend estará en http://localhost:4200
```

---

## Usuarios de Prueba

| Usuario | Password | Rol |
|---------|----------|-----|
| admin | admin123 | ADMIN |
| propietario | owner123 | OWNER |
| usuario | user123 | USER |

---

## Ejecutar Tests

### Backend
```bash
cd backend
mvn clean test

# Ver reporte de cobertura
open target/site/jacoco/index.html
```

### Frontend
```bash
cd frontend
npm test

# Ver reporte de cobertura
open coverage/arriendo-maquinaria-frontend/index.html
```

---

## Verificar que Todo Funciona

### 1. Backend
```bash
curl http://localhost:8080/api/maquinarias
# Debería devolver un JSON con maquinarias
```

### 2. Frontend
- Abrir http://localhost/recetas o http://localhost:4200
- Debería aparecer la pantalla de login
- Login con: usuario / user123
- Debería redirigir al catálogo de maquinarias

---

## Solución de Problemas Comunes

### Error: "no match for platform in manifest" (Mac M1/M2)
```bash
# Si tienes Mac con Apple Silicon (M1/M2), el Dockerfile ya está corregido
# Si persiste el error, forzar la plataforma:
docker-compose build --no-cache
```

### Backend no inicia
```bash
# Verificar que MySQL esté corriendo
docker ps | grep mysql

# Ver logs
docker logs maquinaria-backend
```

### Frontend no carga
```bash
# Limpiar caché de npm
rm -rf node_modules package-lock.json
npm install
```

### Puerto ocupado
```bash
# Ver qué proceso usa el puerto 8080
lsof -i :8080

# Matar el proceso (reemplazar PID)
kill -9 PID
```

---

## Estructura de Endpoints

### Públicos (sin autenticación)
- `GET /api/maquinarias` - Listar maquinarias
- `GET /api/maquinarias/{id}` - Ver detalle
- `POST /api/auth/login` - Login

### Autenticados (requieren token JWT)
- `GET /api/reservas/mis-reservas` - Mis reservas
- `POST /api/reservas` - Crear reserva

### Solo ADMIN/OWNER
- `POST /api/maquinarias` - Crear maquinaria
- `PUT /api/maquinarias/{id}` - Actualizar
- `DELETE /api/maquinarias/{id}` - Eliminar

---

## Siguiente Paso

Ver documentación completa en [README.md](README.md)

