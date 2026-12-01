# Arquitectura

## C4 nivel 1 · contexto

```mermaid
flowchart LR
  V["Persona: visitante y cliente"]
  E["Persona: empleado"]
  A["Persona: administrador"]
  S["Sistema: Portal académico del Museo del Louvre"]
  V -->|"Consulta, registra y compra entradas simuladas"| S
  E -->|"Gestiona exposiciones y consulta compras"| S
  A -->|"Gestiona cuentas, solicitudes y auditoría"| S
```

## C4 nivel 2 · contenedores

```mermaid
flowchart LR
  B["Navegador web<br/>HTML, CSS, Bootstrap y JavaScript"]
  subgraph SISTEMA["Portal académico"]
    subgraph WAR["Aplicación Spring Boot · WAR en Apache Tomcat"]
      MVC["Spring Security / Spring MVC"]
      VISTA["Thymeleaf · HTML del servidor"]
      NEGOCIO["Servicios de negocio · cuentas, catálogo, entradas y bitácora"]
      JPA["Spring Data JPA / Hibernate"]
      MVC -->|"Llamadas Java"| NEGOCIO
      NEGOCIO -->|"Repositorios Java"| JPA
      MVC -->|"Modelo de vista"| VISTA
    end
    BD[("PostgreSQL")]
    JPA <-->|"JDBC · protocolo PostgreSQL (TLS según configuración)"| BD
  end
  B -->|"HTTPS · GET y formularios POST"| MVC
  VISTA -->|"HTTPS · respuestas HTML"| B
```

Thymeleaf, los servicios y los repositorios forman parte del mismo WAR. El navegador envía formularios HTML y recibe páginas HTML. Spring Security autoriza la ruta antes de invocar el controlador. Los servicios transaccionales concentran las reglas de escritura y guardan el evento de auditoría junto con la operación correspondiente. Los eventos de autenticación se registran en los manejadores de Spring Security.

## Capas y MVC

- **Presentación:** los controladores Spring MVC reciben formularios, preparan el modelo y entregan una vista Thymeleaf. La vista genera HTML con estilos Bootstrap y un CSS sencillo.
- **Negocio:** los servicios coordinan aprobaciones, catálogo, compras y auditoría. Por ejemplo, calculan el importe en el servidor y confirman la compra dentro de una transacción.
- **Persistencia:** los repositorios Spring Data JPA consultan entidades y guardan los cambios.
- **Datos:** PostgreSQL mantiene las tablas, claves y restricciones.

En MVC, el **modelo** reúne los datos con los que se renderiza la página, la **vista** es la plantilla Thymeleaf y el **controlador** atiende la petición y elige la respuesta. Los formularios usan `application/x-www-form-urlencoded`. El servidor devuelve `text/html` y en producción el navegador se comunica por HTTPS. JDBC conecta la aplicación con PostgreSQL.
