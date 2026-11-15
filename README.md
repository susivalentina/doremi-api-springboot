# API DoReMi - Sistema de Gestión para una Escuela de Música

API RESTful desarrollada con JAVA y Spring Boot diseñada para administrar las operaciones administrativas y académicas de una escuela de música

## Funcionalidades Principales 
El sistema modela y gestiona 7 entidades principales y sus relaciones:
* **Estudiantes y Profesores:** Registro y administración de perfiles académicos.
* **Clases y Aulas:** Asignación de horarios, materias y espacios físicos.
* **Instrumentos y Préstamos:** Control de inventario de instrumentos musicales y trazabilidad de préstamos a estudiantes.
* **Pagos:** Registro y control de transacciones y mensualidades.

## Arquitectura y Tecnologías
* **Lenguaje:** Java
* **Framework:** Spring Boot (Spring Web, Spring Data JPA / Hibernate)
* **Arquitectura:** Patrón en 4 capas (`Controllers`, `Services`, `Repositories`, `Entities`)
* **Base de Datos:** MySQL / PostgreSQL
* **Pruebas de Endpoints:** Postman

## Endpoints Principales 
`GET / POST / PUT / DELETE ` para `/api/estudiantes`, `/api/profesores`, `/api/clases`, `/api/aulas`, `/api/instrumentos`, `/api/pagos`, `/api/prestamos`.
