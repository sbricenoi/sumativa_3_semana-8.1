# 📦 Comandos para Publicar en GitHub

## 🎯 Paso a Paso para Publicar el Repositorio

### 1️⃣ Inicializar Git (si no está inicializado)

```bash
cd "sumativa_3_semana 8"
git init
```

### 2️⃣ Configurar tu información

```bash
git config user.name "Tu Nombre"
git config user.email "tu@email.com"
```

### 3️⃣ Agregar todos los archivos

```bash
git add .
```

### 4️⃣ Hacer el primer commit

```bash
git commit -m "feat: Sistema completo de arriendo de maquinaria agrícola v1.0.0

- Backend Spring Boot con JWT y Spring Security
- Frontend Angular 17 con componentes standalone
- Tests unitarios con >90% cobertura
- Docker y Docker Compose configurados
- Documentación completa incluida"
```

### 5️⃣ Crear repositorio en GitHub

Opción A: **Desde la web de GitHub**
1. Ve a https://github.com/new
2. Nombre del repositorio: `sistema-arriendo-maquinaria`
3. Descripción: "Sistema de arriendo de maquinaria agrícola con Spring Boot y Angular"
4. Marca como **Público**
5. **NO** inicialices con README (ya lo tienes)
6. Haz clic en "Create repository"

### 6️⃣ Conectar tu repositorio local con GitHub

```bash
# Reemplaza TU_USUARIO con tu usuario de GitHub
git remote add origin https://github.com/TU_USUARIO/sistema-arriendo-maquinaria.git

# O si usas SSH:
git remote add origin git@github.com:TU_USUARIO/sistema-arriendo-maquinaria.git
```

### 7️⃣ Cambiar a rama main (si estás en master)

```bash
git branch -M main
```

### 8️⃣ Subir el código a GitHub

```bash
git push -u origin main
```

---

## 🏷️ Crear Tags y Releases

### Crear un tag de versión

```bash
git tag -a v1.0.0 -m "Versión 1.0.0 - Sistema completo funcional"
git push origin v1.0.0
```

### Crear un Release en GitHub

1. Ve a tu repositorio en GitHub
2. Haz clic en "Releases" → "Create a new release"
3. Selecciona el tag `v1.0.0`
4. Título: "v1.0.0 - Sistema de Arriendo de Maquinaria Agrícola"
5. Descripción:
   ```markdown
   ## 🎉 Primera versión estable
   
   Sistema completo y funcional de arriendo de maquinaria agrícola.
   
   ### ✨ Características principales
   - ✅ Autenticación JWT con Spring Security
   - ✅ CRUD completo de maquinarias
   - ✅ Sistema de reservas con validación
   - ✅ Tests unitarios >90% cobertura
   - ✅ Docker y Docker Compose
   - ✅ Documentación completa
   
   ### 📦 Instalación
   Ver instrucciones en [README.md](README.md)
   
   ### 👥 Usuarios de prueba
   - admin / admin123
   - propietario / owner123
   - usuario / user123
   ```
6. Adjunta el archivo ZIP del proyecto (opcional)
7. Haz clic en "Publish release"

---

## 📝 Comandos Útiles

### Ver estado de Git

```bash
git status
```

### Ver historial de commits

```bash
git log --oneline --graph --all
```

### Crear una rama nueva

```bash
git checkout -b feature/nueva-funcionalidad
```

### Cambiar entre ramas

```bash
git checkout main
git checkout nombre-rama
```

### Actualizar desde GitHub

```bash
git pull origin main
```

### Ver repositorios remotos

```bash
git remote -v
```

---

## 🌐 Configurar GitHub Pages (Opcional)

Si quieres hostear la documentación:

1. Ve a Settings → Pages en tu repositorio
2. Source: Deploy from a branch
3. Branch: `main` → carpeta `docs/`
4. Save

Tu documentación estará en:
```
https://TU_USUARIO.github.io/sistema-arriendo-maquinaria/
```

---

## 🔒 Archivo .gitignore ya incluido

El proyecto ya tiene un `.gitignore` configurado que excluye:
- `node_modules/`
- `target/`
- Archivos de configuración de IDEs
- Archivos temporales
- Logs

---

## 🎯 Checklist antes de publicar

- [x] README.md completo y actualizado
- [x] LICENSE incluida (MIT)
- [x] .gitignore configurado
- [x] Documentación en carpeta docs/
- [x] Tests con >90% cobertura
- [x] Docker y docker-compose funcionales
- [x] CHANGELOG.md actualizado
- [x] CONTRIBUTING.md incluido
- [ ] Verificar que no hay contraseñas o secrets en el código
- [ ] Probar que el build funciona desde cero

---

## 📧 Después de Publicar

Comparte tu repositorio:
```
🚀 Mi proyecto está público en GitHub:
https://github.com/TU_USUARIO/sistema-arriendo-maquinaria

⭐ Dame una estrella si te gusta!
```

---

## 🆘 Solución de Problemas

### Error: "remote origin already exists"

```bash
git remote remove origin
git remote add origin https://github.com/TU_USUARIO/tu-repo.git
```

### Error: "failed to push some refs"

```bash
git pull origin main --rebase
git push origin main
```

### Error de autenticación

Usa un Personal Access Token en lugar de contraseña:
1. GitHub → Settings → Developer settings → Personal access tokens
2. Generate new token (classic)
3. Selecciona `repo` scope
4. Usa el token como contraseña

---

**¡Listo! Tu proyecto ya está público en GitHub** 🎉

