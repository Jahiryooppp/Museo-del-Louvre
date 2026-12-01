# Bocetos de las interfaces

Los bocetos se pueden editar en este archivo Mermaid. En pantallas estrechas, las columnas de la portada y el catálogo se apilan.

```mermaid
flowchart TD
    subgraph Publico["Portada y catálogo"]
        A["Museo del Louvre · Menú"] --> B["Bienvenida · Foto de la pirámide"]
        B --> C["Historia y tarjetas de obras"]
        C --> D["Horarios · Visita · Pie"]
    end
    subgraph Acceso["Inicio de sesión o registro"]
        E["Título"] --> F["Etiquetas y campos"]
        F --> G["Acción principal y mensajes"]
    end
    subgraph Roles["Paneles y comprobante"]
        H["Navegación del perfil"] --> I["Administrador · Filtros y usuarios"]
        H --> J["Empleado · Exposiciones y compras"]
        H --> K["Cliente · Catálogo e historial"]
        K --> L["Cantidad → Resumen → Comprobante"]
    end
```

## Conclusiones técnicas

1. MVC permite que las vistas cambien de tema mientras los controladores conservan las rutas y los servicios mantienen las reglas.
2. Las transacciones y la referencia única de compra permiten guardar el encabezado, el detalle y la auditoría en conjunto y evitar confirmaciones repetidas.
3. Las restricciones de PostgreSQL complementan las validaciones de Spring y conservan la relación entre obras, cuentas y comprobantes.

## Conclusiones metodológicas

1. Inventariar las funciones de referencia antes de cambiar la temática ayuda a comprobar que los tres perfiles conservan sus recorridos.
2. Verificar horarios y licencias antes de incorporar contenido permite distinguir información oficial de datos de demostración.
3. Probar cada etapa con una base separada y revisar las pantallas con teclado y varios tamaños permite encontrar fallos de datos y de interfaz antes de entregar.
