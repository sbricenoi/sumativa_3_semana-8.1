# Solución de Errores de Build

## ✅ Errores Corregidos

He solucionado los problemas de sintaxis en los componentes de Angular:

1. **Componente Maquinarias**: Reemplazado pipe `| number` por método `formatPrecio()`
2. **Componente Reservas**: Reemplazado pipe `| number` por método `formatMonto()`
3. **Dockerfile Backend**: Cambiado a imagen compatible con Mac M1/M2

## 🚀 Cómo Ejecutar Ahora

### Opción 1: Script Automático (Recomendado)

```bash
# Dar permisos de ejecución al script
chmod +x fix-and-rebuild.sh

# Ejecutar el script
./fix-and-rebuild.sh
```

### Opción 2: Comandos Manuales

```bash
# 1. Limpiar todo
docker-compose down -v
docker system prune -f

# 2. Reconstruir sin caché (IMPORTANTE)
docker-compose build --no-cache

# 3. Iniciar servicios
docker-compose up
```

## ⏱️ Tiempo Estimado

- **Limpieza**: 30 segundos
- **Build backend**: 3-5 minutos
- **Build frontend**: 2-3 minutos
- **Inicio**: 1 minuto
- **TOTAL**: ~6-10 minutos

## 📊 Progreso Esperado

Verás algo como esto:

```
✓ mysql     Started (healthcheck passed)
✓ backend   Started
✓ frontend  Started

Backend listening on port 8080
Frontend served on port 80
```

## 🌐 Acceder a la Aplicación

Una vez completado:

```
Frontend: http://localhost/recetas
Backend:  http://localhost:8080/api/maquinarias
```

## 🧪 Verificar que Funciona

```bash
# Probar el backend
curl http://localhost:8080/api/maquinarias

# Debería devolver JSON con lista de maquinarias
```

## 👥 Usuarios de Prueba

- **usuario** / user123
- **propietario** / owner123
- **admin** / admin123

## ⚠️ Si Aún Hay Problemas

### Error: "port is already allocated"

```bash
# Ver qué está usando el puerto
lsof -i :8080
lsof -i :80

# Matar el proceso (reemplazar PID)
kill -9 <PID>
```

### Error: "Cannot connect to Docker daemon"

```bash
# Verificar que Docker Desktop está corriendo
open -a Docker

# Esperar a que el icono de Docker esté activo
```

### Frontend no carga

```bash
# Limpiar build del frontend manualmente
cd frontend
rm -rf node_modules dist .angular
cd ..

# Reconstruir
docker-compose build --no-cache frontend
docker-compose up
```

## 📝 Cambios Realizados

### frontend/src/app/components/maquinarias/maquinarias.component.ts
```typescript
// Antes (problemático con pipes en build)
<p>Precio: ${{ maquinaria.precioDiario | number }}</p>

// Después (usando método)
<p>Precio: ${{ formatPrecio(maquinaria.precioDiario) }}</p>

// Nuevo método en la clase
formatPrecio(precio: number): string {
  return precio.toLocaleString('es-CL');
}
```

### backend/Dockerfile
```dockerfile
# Antes (no compatible con Mac M1/M2)
FROM eclipse-temurin:17-jre-alpine

# Después (compatible con todas las plataformas)
FROM eclipse-temurin:17-jre
```

## ✅ Próximos Pasos

1. Ejecutar el script o los comandos manuales
2. Esperar a que termine el build (~8 minutos)
3. Abrir http://localhost/recetas
4. Hacer login con usuario / user123
5. ¡Disfrutar del sistema funcionando!

---

**Nota**: El build puede tardar la primera vez porque descarga todas las dependencias de Maven y npm. Los builds posteriores serán más rápidos.

