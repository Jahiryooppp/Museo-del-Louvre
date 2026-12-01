# Museo del Louvre

Proyecto académico independiente sobre el Museo del Louvre de París. Usa Java 25, Spring Boot, Spring Security, Thymeleaf, Bootstrap 5.3, Spring Data JPA y PostgreSQL 17. Incluye catálogo de obras, registro y aprobación de cuentas, tres perfiles, compras simuladas en euros y bitácora.

## Tecnologías y requisitos

- **Aplicación:** JDK 25, Spring Boot, Spring MVC, Spring Security y Spring Data JPA.
- **Interfaz:** Thymeleaf, HTML, CSS, JavaScript y Bootstrap 5.3.
- **Datos:** PostgreSQL 17. pgAdmin 4 es opcional para la administración.
- **Herramientas:** VS Code con las extensiones de Java y Spring Boot. Maven permite compilar, ejecutar las pruebas y generar el WAR.

## Funcionalidades y roles

El portal público muestra la historia, el horario de referencia y el catálogo del museo. El registro público genera una solicitud de cliente.

| Rol | Funciones |
| --- | --- |
| Administrador | Gestionar usuarios y roles, bloquear cuentas, aprobar o rechazar solicitudes y consultar la bitácora. |
| Empleado | Crear, editar y archivar exposiciones. Consultar compras y comprobantes. |
| Cliente | Explorar exposiciones, simular una compra, consultar su historial y cambiar su contraseña. |

La **bitácora** registra la fecha, el responsable, la acción y el registro afectado en operaciones como aprobaciones, cambios de catálogo y compras. Los administradores pueden filtrar los eventos.

Las **compras simuladas** calculan el precio en el servidor y guardan el comprobante en PostgreSQL. Los importes se muestran en euros de demostración y el proceso no realiza pagos reales. Cada cliente solo puede consultar sus propios comprobantes.

## Estructura del proyecto

| Ruta | Contenido |
| --- | --- |
| `src/main/java/com/museo/louvre/` | Controladores MVC, servicios, seguridad, repositorios y entidades. |
| `src/main/resources/templates/` | Vistas Thymeleaf del sitio público y los tres paneles. |
| `src/main/resources/static/` | Estilos, JavaScript, recursos de Bootstrap e imágenes con créditos. |
| `src/test/` | Pruebas de integración. |
| `database/` | Creación de tablas y datos de demostración. |
| `docs/` | Diagramas, documentación técnica y guía de despliegue. |
| `.vscode/` | Configuración compartida de ejecución y depuración. |

## Contexto académico

Práctica de Ingeniería en Ciencias de la Computación. El proyecto aplica MVC y arquitectura en capas, persistencia relacional, control de acceso por roles y pruebas de integración en una aplicación web de museo.

## Abrir en VS Code

1. Extrae el ZIP o abre la carpeta del proyecto. En VS Code selecciona **Archivo → Abrir carpeta** y elige la carpeta que contiene `pom.xml`.
2. Instala JDK 25 y las extensiones recomendadas **Extension Pack for Java** y **Spring Boot Extension Pack**. Comprueba el JDK con **Java: Configure Java Runtime**. Para usar Maven desde la terminal instala Maven y confirma que `mvn -v` muestra Java 25.
3. Crea e inicializa PostgreSQL como se indica abajo. Después copia `.env.example` a `.env`, configura los valores y pulsa **F5** con **Museo del Louvre · Spring Boot local** seleccionado.

## Crear la base de datos en pgAdmin 4

1. Conéctate al servidor PostgreSQL 17 local. Si el rol `museo` ya existe, usa su contraseña actual. Si todavía no existe, en **Login/Group Roles → Create → Login/Group Role** crea el rol `museo`, asigna una contraseña y activa **Can login?**.
2. En **Databases → Create → Database**, escribe `museo_louvre` y elige `museo` como propietario. Guarda. Los permisos de propietario quedan limitados a la base nueva.
3. Conéctate como `museo` y selecciona **museo_louvre → Query Tool**. Abre `database/museo_louvre.sql` con el icono de carpeta y ejecuta con **F5**. Si solo tienes una conexión administrativa, registra otra conexión con usuario `museo` para que ese usuario sea propietario de las tablas.
4. Actualiza **Schemas → public → Tables**. Debes ver siete tablas y tres registros iniciales en `exposiciones`.

Desde la terminal, la alternativa al paso 3 es:

```powershell
psql -h localhost -p 5432 -U museo -d museo_louvre -v ON_ERROR_STOP=1 -f database/museo_louvre.sql
```

## Configurar y ejecutar

En PowerShell, desde la raíz del proyecto:

```powershell
Copy-Item .env.example .env
```

En el nuevo `.env`, conserva `DB_NAME=museo_louvre` y coloca la contraseña actual de PostgreSQL en `DB_PASSWORD`. Si usas los valores predeterminados, `DB_HOST=localhost`, `DB_PORT=5432`, `DB_SCHEMA=public` y `DB_USER=museo` ya están configurados.

Para probar los paneles, escribe un correo y una contraseña propios para cada par `MUSEO_ADMIN_EMAIL` / `MUSEO_ADMIN_PASSWORD` y `MUSEO_EMPLEADO_EMAIL` / `MUSEO_EMPLEADO_PASSWORD`. Las contraseñas tienen un mínimo de ocho caracteres y un máximo de 72 bytes UTF-8. El arranque crea las cuentas iniciales si esos correos todavía están libres. El registro público crea clientes que requieren aprobación. Git excluye `.env`.

Pulsa **F5**. VS Code carga `.env` desde `.vscode/launch.json`. Abre `http://localhost:8080/`. Si ejecutas `mvn spring-boot:run` desde la terminal en lugar de usar F5, define antes las mismas variables en el entorno del proceso.

## Pruebas y WAR

Crea una base separada `museo_louvre_pruebas`, también propiedad de `museo`. La suite carga el SQL automáticamente y limpia las tablas transaccionales de esa base entre pruebas.

```powershell
$env:TEST_DB_URL = 'jdbc:postgresql://localhost:5432/museo_louvre_pruebas'
$env:TEST_DB_USER = 'museo'
# Define TEST_DB_PASSWORD con la contraseña de tu PostgreSQL en esta terminal.
mvn clean verify
```

El WAR queda en `target/museo-louvre.war`. Para construirlo sin volver a ejecutar las pruebas, usa `mvn -DskipTests package`. Para Tomcat externo, consulta la guía institucional. [Despliegue](docs/despliegue.md)

## Documentación

- [Descripción, requisitos y mapa del sitio](docs/sistema.md)
- [Bocetos y conclusiones](docs/diseno-y-conclusiones.md)
- [C4, capas y MVC](docs/arquitectura.md)
- [Modelos lógico y físico](docs/base-de-datos.md)
- [Pruebas y accesibilidad WCAG 2.2](docs/pruebas.md)
- [Fuentes y créditos](docs/fuentes.md)
