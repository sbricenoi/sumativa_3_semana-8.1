# Contribuir al Proyecto

¡Gracias por tu interés en contribuir al Sistema de Arriendo de Maquinaria Agrícola!

## 🚀 Cómo Empezar

1. **Fork el repositorio**
2. **Clona tu fork**
   ```bash
   git clone https://github.com/TU_USUARIO/sumativa_3_semana8.git
   ```
3. **Crea una rama para tu feature**
   ```bash
   git checkout -b feature/nueva-funcionalidad
   ```

## 📝 Convenciones de Código

### Backend (Java/Spring Boot)
- Usar nombres descriptivos en inglés
- Seguir las convenciones de Java (PascalCase para clases, camelCase para métodos)
- Documentar métodos públicos con JavaDoc
- Mantener cobertura de tests > 90%

### Frontend (Angular/TypeScript)
- Componentes en kebab-case
- Servicios con sufijo `.service.ts`
- Usar tipos de TypeScript siempre
- Tests unitarios para cada componente

## 🧪 Tests

Antes de hacer commit, asegúrate de que todos los tests pasen:

```bash
# Backend
cd backend
mvn test

# Frontend
cd frontend
npm test
```

## 📦 Commits

Usa mensajes de commit descriptivos:

```
feat: Agregar filtro de búsqueda por categoría
fix: Corregir validación de fechas en reservas
docs: Actualizar README con nuevas instrucciones
test: Agregar tests para MaquinariaService
```

## 🔄 Pull Requests

1. Actualiza tu rama con main antes de crear el PR
2. Asegúrate de que todos los tests pasen
3. Describe claramente los cambios realizados
4. Referencia issues relacionados si los hay

## 📋 Checklist para PR

- [ ] Código sigue las convenciones del proyecto
- [ ] Tests agregados o actualizados
- [ ] Documentación actualizada
- [ ] Cobertura de tests > 90%
- [ ] Build pasa exitosamente
- [ ] No hay conflictos con main

## 🐛 Reportar Bugs

Usa el template de issues de GitHub e incluye:
- Descripción del problema
- Pasos para reproducir
- Comportamiento esperado vs actual
- Screenshots si aplica
- Versión del sistema

## 💡 Sugerir Mejoras

Abre un issue con la etiqueta "enhancement" describiendo:
- La funcionalidad propuesta
- Casos de uso
- Beneficios para los usuarios

## 📧 Contacto

Para preguntas sobre contribuciones, abre un issue o contacta al equipo.

---

¡Gracias por contribuir! 🎉

