# Plan de pruebas

## Suite automatizada

Ejecuta `mvn clean verify` con Java 25 y una base PostgreSQL cuyo nombre termine en `_pruebas`. La suite usa JUnit 5, Spring Boot Test, MockMvc y PostgreSQL real. Carga el DDL/DML del proyecto en la base dedicada antes de iniciar el contexto. Consulta la configuración de variables en el README. [Configuración de pruebas](../README.md#pruebas-y-war)

| Caso | Verificación |
| --- | --- |
| Sitio público | Portada, historia, catálogo, detalle, formularios de acceso y recursos locales. |
| Registro | Sintaxis de correo, contraseña corta, confirmación, unicidad sin distinguir mayúsculas, BCrypt, rol cliente y evento. |
| Aprobación | Inicio de sesión denegado pendiente o rechazado. Inicio de sesión permitido tras la aprobación. Auditoría de decisiones. |
| Autorización | Redirecciones por rol, accesos cruzados denegados, solicitud POST sin CSRF denegada y cierre de sesión auditado. |
| Usuarios | Alta, edición, búsqueda y filtros por bloqueo y estado de solicitud. Bloqueo efectivo sobre sesiones activas y desbloqueo auditado. |
| Exposiciones | Alta, consulta, filtros, edición, disponibilidad, archivado y eventos de auditoría. |
| Compras | Validación de cantidad, resumen, importe calculado en servidor, confirmación idempotente al generar otro resumen, historial propio y consulta del comprobante por el empleado. |
| Contraseña | Validación de contraseña actual, cambio efectivo, cierre de sesión y auditoría. |

## Prueba del WAR externo

1. Carga el WAR en un Tomcat 10.1 con el perfil `prod` y una base PostgreSQL inicializada.
2. Abre el contexto `/museo-louvre/` y visita el catálogo, la página de login y la página de registro.
3. Comprueba en red que la sesión utiliza `Secure`, `HttpOnly`, `SameSite=Lax` y una ruta limitada al contexto.
4. Inicia sesión por HTTPS con una cuenta de prueba. Verifica el panel correspondiente y que las rutas de otro rol devuelven 403.

## Accesibilidad y Lighthouse

- Recorre portada, registro, compra y paneles con Tab, Mayús+Tab y Enter. Comprueba el enlace para saltar al contenido, foco visible y funcionamiento del menú en una pantalla estrecha.
- Haz zoom hasta 200 %, prueba orientación vertical y horizontal y verifica que el contenido siga visible. En las tablas anchas, comprueba el desplazamiento horizontal.
- Comprueba con lector de pantalla los nombres de los campos, los encabezados de las tablas y los avisos de error. Activa la opción de movimiento reducido del sistema y revisa la portada.
- En Chrome DevTools, abre **Lighthouse**, elige **Mobile** y ejecuta la auditoría de la página. Repite en Desktop y sobre las rutas de interés. Para medir rutas privadas, ingresa primero y audita desde la sesión abierta.

Lighthouse mide una selección de criterios. La verificación WCAG 2.2 AA también requiere las comprobaciones manuales anteriores.

## Resultados de entrega

El 1 de diciembre de 2026, `mvn clean verify` compiló con Java 25, ejecutó 8 pruebas de integración con PostgreSQL 17 y generó `target/museo-louvre.war`. Hubo 0 fallos, 0 errores y 0 omitidas.

En Chromium se verificó la portada a 390 y 1440 píxeles, el menú móvil, el enlace para saltar al contenido y el recorrido local de registro, aprobación, inicio de sesión, compra e historial. La base independiente tenía las siete tablas y las tres obras iniciales.

Lighthouse móvil dio **100/100 en accesibilidad para la portada**. Este resultado corresponde a la auditoría automática de esa página. La evaluación completa de WCAG 2.2 y el despliegue institucional quedan pendientes.
