# Spring Boot 3

Repositorio personal de **notas, ejemplos y ejercicios prácticos con [Java](https://www.java.com/) y [Spring Boot](https://spring.io/projects/spring-boot)**.

El objetivo principal de este repositorio es servir como:
- **Referencia rápida** para repasar conceptos de Java y Spring Boot.
- **Apoyo para resolver dudas** sobre arquitectura en capas y configuración de proyectos.
- **Recordatorio práctico** de sintaxis, anotaciones y patrones del ecosistema Spring Boot.

No pretende ser un curso completo ni una guía oficial, sino un conjunto de apuntes organizados que pueden resultar útiles tanto para mí como para cualquier persona que esté iniciando o reforzando conocimientos en Java y Spring Boot.

## Tecnologías y Versiones

| Tecnología          | Versión  | Descripción                                       |
|---------------------|----------|---------------------------------------------------|
| Java                | 21       | Lenguaje principal del proyecto                   |
| Spring Boot         | 3.5.16   | Framework principal para la aplicación            |
| Spring Web (MVC)    | - | Manejo de rutas HTTP y controladores                     |
| Spring Data JPA     | - | Mapea objetos Java a tablas relacionales sin SQL         |
| Hibernate           | - | ORM utilizado internamente por Spring Data JPA           |
| Thymeleaf           | - | Motor de plantillas para las vistas HTML                 |
| PostgreSQL          | 15       | Base de datos relacional                          |
| Lombok              | - | Reducción de código (getters, setters, etc.)             |
| Maven               | - | Herramienta de construcción y gestión de dependencias    |

## Arquitectura

El proyecto sigue una **arquitectura en capas**. En la capa de presentación se usa **MVC** (Spring MVC + Thymeleaf).

**Presentación (MVC)**
- **Vista**: Renderiza el HTML con los datos usando Thymeleaf.
- **Controlador**: Recibe las peticiones HTTP y delega la lógica al servicio.

**Negocio**
- **Servicio**: Contiene la lógica de negocio, definido por una interfaz (`ITareaServicio`) y su implementación (`TareaServicio`).

**Persistencia**
- **Repositorio**: Extiende `JpaRepository` para el acceso a datos (sin código SQL manual).
- **Modelo**: Entidades JPA (`Tarea`, `Estado`) que se mapean a tablas. Es el modelo de dominio, no el `Model` de MVC.

## Estructura del Proyecto

```
src/
└── main/
    ├── java/app/tareas/
    │   ├── controlador/
    │   │   └── TareaControlador.java     # Controlador MVC (rutas GET/POST)
    │   ├── modelo/
    │   │   ├── Tarea.java                # Entidad JPA
    │   │   └── Estado.java               # Entidad JPA
    │   ├── repositorio/
    │   │   └── TareaRepositorio.java     # Repositorio JPA (extiende JpaRepository)
    │   ├── servicio/
    │   │   ├── ITareaServicio.java       # Interfaz del servicio
    │   │   └── TareaServicio.java        # Implementación del servicio
    │   ├── TareasApplication.java        # Clase aplicación consola
    │   └── TareasWeb.java                # Clase aplicación web
    └── resources/
        ├── templates/
        │   ├── index.html                # Listado de tareas
        │   ├── crear.html                # Formulario de creación
        │   ├── editar.html               # Formulario de edición
        │   └── fragmentos/               # Fragmentos reutilizables de Thymeleaf
        └── application.properties        # Configuración de la app y base de datos
```

## Notas

- Ideal para consulta rápida más que para lectura lineal.
- El proyecto usa `ddl-auto=update`, lo que significa que Hibernate crea/actualiza las tablas automáticamente según las entidades.
