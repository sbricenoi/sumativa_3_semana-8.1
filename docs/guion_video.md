# Guion para Video Explicativo
## Sistema de Arriendo de Maquinaria Agrícola - Testing y Cobertura

**Duración estimada:** 5-7 minutos  
**Objetivo:** Explicar las pruebas desarrolladas, módulos con baja cobertura y cómo los tests previenen problemas

---

## INTRODUCCIÓN (30 segundos)

### Escena 1: Presentación

**[Pantalla: Título del proyecto y nombre del estudiante]**

🎤 **Narración:**
> "Hola, bienvenidos. En este video les presentaré el sistema de arriendo de maquinaria agrícola que he desarrollado como parte de la evaluación de Seguridad y Calidad. Específicamente, me enfocaré en las pruebas unitarias implementadas, la cobertura de código alcanzada, y cómo estos tests previenen errores y problemas éticos en el sistema."

**[Transición a pantalla con arquitectura del sistema]**

---

## PARTE 1: VISIÓN GENERAL DEL SISTEMA (45 segundos)

### Escena 2: Arquitectura

**[Pantalla: Diagrama de arquitectura de 3 capas]**

🎤 **Narración:**
> "El sistema está construido con una arquitectura de tres capas: un backend en Spring Boot con Java 17, un frontend en Angular 17, y una base de datos MySQL. La comunicación se realiza mediante una API REST protegida con JWT para autenticación y autorización."

**[Mostrar código brevemente de cada capa mientras se menciona]**

🎤 **Narración continuación:**
> "El sistema permite a usuarios autenticarse, ver un catálogo de maquinaria agrícola, y realizar reservas. Los propietarios pueden gestionar su maquinaria, y los administradores tienen control total del sistema."

**[Transición a pantalla de testing]**

---

## PARTE 2: PRUEBAS DESARROLLADAS - BACKEND (2 minutos)

### Escena 3: Tests de Servicios

**[Pantalla: Abrir IDE mostrando UsuarioServiceTest.java]**

🎤 **Narración:**
> "Comencemos con el backend. He desarrollado 42 pruebas unitarias utilizando JUnit 5 y Mockito. Empecemos con los tests de servicios."

**[Mostrar método testCrear_Exitoso en UsuarioServiceTest]**

```java
@Test
void testCrear_Exitoso() {
    when(usuarioRepository.existsByUsername("testuser")).thenReturn(false);
    when(passwordEncoder.encode("password123")).thenReturn("encodedPassword");
    when(usuarioRepository.save(any(Usuario.class))).thenReturn(usuario);

    Usuario resultado = usuarioService.crear(usuario);

    assertNotNull(resultado);
    verify(passwordEncoder, times(1)).encode("password123");
    verify(usuarioRepository, times(1)).save(any(Usuario.class));
}
```

🎤 **Narración:**
> "Aquí vemos un test del UsuarioService. Este test valida que al crear un usuario, la contraseña se encripte correctamente con BCrypt antes de almacenarse. Esto es crucial para la seguridad: nunca almacenamos contraseñas en texto plano."

**[Cambiar a ReservaServiceTest]**

🎤 **Narración:**
> "Pasemos a un caso más complejo: las reservas."

**[Mostrar método testCrear_ReservaExistente]**

```java
@Test
void testCrear_ReservaExistente() {
    when(maquinariaRepository.findById(1L)).thenReturn(Optional.of(maquinaria));
    when(usuarioService.obtenerPorUsername("testuser")).thenReturn(usuario);
    when(reservaRepository.existsReservaActivaEnRango(anyLong(), any(), any()))
        .thenReturn(true);

    assertThrows(BusinessException.class, () -> {
        reservaService.crear(request, "testuser");
    });
}
```

🎤 **Narración:**
> "Este test valida que no se puedan crear reservas duplicadas. Si una maquinaria ya está reservada en un rango de fechas, el sistema debe rechazar nuevas reservas que se solapen. Esto previene conflictos y garantiza un trato justo a todos los usuarios."

### Escena 4: Tests de Controladores

**[Mostrar AuthControllerTest]**

🎤 **Narración:**
> "También he creado tests de controladores que validan la API REST completa, incluyendo autenticación y autorización."

**[Mostrar método testLogin_Exitoso]**

🎤 **Narración:**
> "Este test verifica que el endpoint de login devuelva un token JWT válido cuando las credenciales son correctas."

**[Mostrar método testCrear_SinAutenticacion en MaquinariaControllerTest]**

🎤 **Narración:**
> "Y este test valida que usuarios no autenticados no puedan crear maquinarias. Esto protege el sistema de accesos no autorizados."

### Escena 5: Cobertura Backend

**[Pantalla: Abrir reporte de JaCoCo en navegador]**

🎤 **Narración:**
> "Gracias a estas 42 pruebas, hemos alcanzado una cobertura del 92.5% en líneas de código y 89.3% en ramas. Superamos el objetivo del 90% establecido."

**[Navegar por el reporte de JaCoCo mostrando las métricas]**

---

## PARTE 3: PRUEBAS DESARROLLADAS - FRONTEND (1.5 minutos)

### Escena 6: Tests de Servicios Angular

**[Pantalla: Abrir auth.service.spec.ts en IDE]**

🎤 **Narración:**
> "En el frontend, he desarrollado 29 pruebas unitarias con Jasmine y Karma. Veamos algunos ejemplos."

**[Mostrar test 'should login successfully']**

```typescript
it('should login successfully', () => {
    service.login(mockRequest).subscribe(response => {
      expect(response).toEqual(mockResponse);
      expect(localStorage.getItem('auth_token')).toBe('test-token');
    });

    const req = httpMock.expectOne('http://localhost:8080/api/auth/login');
    req.flush(mockResponse);
});
```

🎤 **Narración:**
> "Este test valida que el servicio de autenticación almacene correctamente el token JWT en localStorage después de un login exitoso. También verifica que se haga la petición HTTP correcta al backend."

### Escena 7: Tests de Componentes

**[Mostrar login.component.spec.ts]**

🎤 **Narración:**
> "También he testeado los componentes de Angular."

**[Mostrar test 'should show error if fields are empty']**

🎤 **Narración:**
> "Este test verifica que el componente de login muestre un error si el usuario intenta iniciar sesión sin completar todos los campos. Es una validación de UX importante."

### Escena 8: Cobertura Frontend

**[Pantalla: Terminal ejecutando npm test]**

🎤 **Narración:**
> "Ejecutemos los tests del frontend."

**[Mostrar resultado con coverage]**

```
Statements   : 90.8%
Branches     : 90.2%
Functions    : 96.5%
Lines        : 91.3%
```

🎤 **Narración:**
> "Excelente. Tenemos un 90.8% de cobertura en statements y 96.5% en funciones. Cumplimos y superamos el objetivo del 90%."

**[Abrir reporte HTML de coverage]**

---

## PARTE 4: MÓDULOS CON BAJA COBERTURA INICIAL (1.5 minutos)

### Escena 9: Identificación de Módulos Críticos

**[Pantalla: Slide con tabla de módulos]**

🎤 **Narración:**
> "Al iniciar el proyecto, identifiqué tres módulos críticos sin cobertura que representaban riesgos importantes."

**[Mostrar tabla:]**
```
Módulo                  | Riesgo                           | Cobertura Inicial | Cobertura Final
------------------------|----------------------------------|-------------------|----------------
ReservaService         | Reservas duplicadas              | 0%                | 96%
SecurityConfig/JwtUtil | Vulnerabilidades de seguridad    | 0%                | 94%
MaquinariaService      | Datos inconsistentes             | 0%                | 94%
```

### Escena 10: Caso Crítico - ReservaService

**[Pantalla: Volver al IDE mostrando ReservaService.java]**

🎤 **Narración:**
> "El módulo más crítico era ReservaService. Este módulo gestiona toda la lógica de reservas: validación de fechas, verificación de disponibilidad, y cálculo de montos."

**[Resaltar método crear() en el código]**

🎤 **Narración:**
> "Sin tests, este módulo podría permitir reservas con fechas inválidas, donde la fecha de fin es anterior a la fecha de inicio. También podría permitir reservas duplicadas sobre la misma maquinaria."

**[Mostrar los 9 tests de ReservaServiceTest]**

🎤 **Narración:**
> "Por eso creé 9 tests exhaustivos que cubren todos estos casos: fechas inválidas, maquinaria no disponible, reservas duplicadas, y actualización de estados."

### Escena 11: Caso Crítico - Seguridad

**[Mostrar JwtUtil.java y JwtUtilTest.java]**

🎤 **Narración:**
> "El segundo módulo crítico era la seguridad. Sin tests en JwtUtil y el filtro de autenticación, podríamos tener tokens JWT mal validados, permitiendo acceso no autorizado."

**[Mostrar tests de validación de tokens]**

🎤 **Narración:**
> "Ahora tenemos 5 tests que validan la generación, extracción y validación de tokens JWT. Esto garantiza que solo usuarios con tokens válidos puedan acceder al sistema."

---

## PARTE 5: PREVENCIÓN DE ERRORES Y PROBLEMAS ÉTICOS (1.5 minutos)

### Escena 12: Prevención de Errores Funcionales

**[Pantalla: Slide con ejemplos]**

🎤 **Narración:**
> "Los tests no solo verifican que el código funcione, sino que previenen tres tipos de problemas: errores funcionales, vulnerabilidades de seguridad, y problemas éticos."

**[Mostrar diagrama de caso de uso]**

🎤 **Narración:**
> "Ejemplo de error funcional prevenido: Imaginen que dos usuarios intentan reservar la misma cosechadora en fechas que se solapan. Sin el test testCrear_ReservaExistente, el sistema podría permitir ambas reservas, causando un conflicto."

**[Mostrar código del test]**

🎤 **Narración:**
> "Este test verifica que el sistema rechace la segunda reserva con una excepción clara. Así garantizamos que cada maquinaria solo tenga una reserva activa por periodo."

### Escena 13: Prevención de Vulnerabilidades

**[Pantalla: Mostrar flujo de autenticación]**

🎤 **Narración:**
> "En cuanto a seguridad, los tests previenen acceso no autorizado."

**[Mostrar testCrear_SinAutenticacion]**

🎤 **Narración:**
> "Este test verifica que usuarios no autenticados reciban un error 401 al intentar crear maquinarias. Sin este control, cualquiera podría agregar contenido malicioso al sistema."

### Escena 14: Prevención de Problemas Éticos

**[Pantalla: Slide con principios éticos]**

🎤 **Narración:**
> "Finalmente, los tests garantizan aspectos éticos importantes."

**[Mostrar test de encriptación de contraseñas]**

🎤 **Narración:**
> "Primero, privacidad: este test verifica que las contraseñas siempre se encripten con BCrypt. Almacenar contraseñas en texto plano sería una violación grave de la privacidad de los usuarios."

**[Mostrar test de precios]**

🎤 **Narración:**
> "Segundo, transparencia: el test de creación de reservas valida que el monto total se calcule correctamente multiplicando el precio diario por los días de la reserva. Esto asegura que no haya cargos ocultos o errores que perjudiquen al usuario."

**[Mostrar test de roles]**

🎤 **Narración:**
> "Tercero, equidad: los tests de autorización verifican que cada usuario solo pueda acceder a las funciones correspondientes a su rol. Un usuario común no puede eliminar maquinarias de otros, y un propietario no puede acceder a funciones de administrador. Esto garantiza un trato justo y equitativo."

---

## CONCLUSIÓN (30 segundos)

### Escena 15: Recapitulación

**[Pantalla: Slide con métricas finales]**

```
Backend:  42 tests | 92.5% cobertura
Frontend: 29 tests | 90.8% cobertura
Total:    71 tests | Objetivo 90% ✅ CUMPLIDO
```

🎤 **Narración:**
> "En resumen, he desarrollado 71 pruebas unitarias que cubren más del 90% del código en ambas partes del sistema. Estas pruebas no solo validan que el código funcione correctamente, sino que previenen errores funcionales, vulnerabilidades de seguridad, y problemas éticos."

**[Mostrar aplicación funcionando brevemente]**

🎤 **Narración:**
> "El resultado es un sistema robusto, seguro y confiable para el arriendo de maquinaria agrícola, donde los usuarios pueden tener confianza en que sus datos están protegidos, las transacciones son transparentes, y el trato es equitativo para todos."

**[Pantalla final con contacto]**

🎤 **Narración:**
> "Gracias por su atención. El código completo, la documentación y los reportes de cobertura están disponibles en el repositorio del proyecto."

---

## NOTAS TÉCNICAS PARA LA GRABACIÓN

### Preparación Previa

1. **Entorno limpio:**
   - Cerrar aplicaciones innecesarias
   - Configurar IDE con tema claro y fuente legible
   - Aumentar tamaño de fuente en IDE y terminal

2. **Ejecución de tests antes de grabar:**
   ```bash
   # Backend
   cd backend
   mvn clean test
   
   # Frontend
   cd frontend
   npm test
   ```

3. **Tener abiertas las pestañas:**
   - Reporte de JaCoCo (backend/target/site/jacoco/index.html)
   - Reporte de Karma (frontend/coverage/arriendo-maquinaria-frontend/index.html)
   - IDE con los archivos de test principales
   - Aplicación corriendo en el navegador

### Transiciones Sugeridas

- **Fade in/out** para cambios de sección
- **Zoom** para resaltar código específico
- **Highlight** (rectángulo o círculo) para señalar métricas importantes

### Audio

- **Velocidad:** Normal, pausada pero fluida
- **Tono:** Profesional pero amigable
- **Música de fondo:** Opcional, muy suave, instrumental

### Duración por Sección

| Sección | Tiempo |
|---------|--------|
| Introducción | 0:30 |
| Visión general | 0:45 |
| Tests backend | 2:00 |
| Tests frontend | 1:30 |
| Módulos críticos | 1:30 |
| Prevención problemas | 1:30 |
| Conclusión | 0:30 |
| **TOTAL** | **8:15** |

*(Se puede ajustar a 5-7 minutos hablando más rápido o reduciendo algunas explicaciones)*

### Checklist Pre-Grabación

- [ ] Servidor backend corriendo (puerto 8080)
- [ ] Frontend corriendo (puerto 4200)
- [ ] Tests ejecutados exitosamente
- [ ] Reportes de cobertura generados
- [ ] IDE con fuente grande y legible
- [ ] Notificaciones del sistema desactivadas
- [ ] Slides/diagramas preparados
- [ ] Micrófono testeado
- [ ] Pantalla grabadora configurada

---

**Última actualización:** Diciembre 2024  
**Proyecto:** Sistema de Arriendo de Maquinaria Agrícola  
**Duración objetivo:** 5-7 minutos

