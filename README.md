# Tasks API — Backend (Planificador de Tareas)

API REST desarrollada con **Spring Boot** y **PostgreSQL** para gestionar tareas (crear, listar, consultar por ID, actualizar y eliminar), pensada para conectarse con el frontend del planificador de tareas[cite: 2, 4, 5].

## Tecnologías y herramientas utilizadas

* **Lenguaje:** Java (JDK)[cite: 2]
* **Framework:** Spring Boot (`Spring Web`, `Spring Data JPA`, `Validation`)[cite: 2]
* **Base de datos:** PostgreSQL[cite: 2]
* **Persistencia / ORM:** Hibernate / Spring Data JPA[cite: 2]
* **Documentación / Pruebas:** Swagger UI / SpringDoc, Postman o cURL[cite: 5]
* **Control de versiones:** Git y GitHub

## Estructura del proyecto

La aplicación sigue una arquitectura en capas organizada bajo el paquete base `com.tasks.tasks_api`[cite: 6]:

```text
tasks_api/
├── src/
│   └── main/
│       ├── java/
│       │   └── com/tasks/tasks_api/
│       │       ├── controller/
│       │       │   └── TasksController.java
│       │       ├── dto/
│       │       │   ├── TasksRequest.java
│       │       │   └── TasksResponse.java
│       │       ├── exception/
│       │       │   └── ManejadorDeErrores.java
│       │       ├── model/
│       │       │   └── Tasks.java
│       │       ├── repository/
│       │       │   └── TasksRepository.java
│       │       ├── services/
│       │       │   └── TasksService.java
│       │       └── TasksApiApplication.java
│       └── resources/
│           └── application.properties
└── pom.xml
```[cite: 3, 6]

### Descripción de cada capa

* **`controller` (`TasksController`)**: Expone los endpoints REST bajo la ruta `/api/tasks`, recibe y valida las peticiones HTTP (`@Valid`, `@RequestBody`, `@PathVariable`) y devuelve los códigos de estado correspondientes[cite: 4].
* **`dto` (`TasksRequest` y `TasksResponse`)**: Separa el contrato de entrada y salida de la API respecto a la entidad de base de datos, incluyendo validaciones en la entrada y métodos de mapeo (`aEntidad()` y `desde(...)`).
* **`model` (`Tasks`)**: Entidad JPA mapeada a la tabla `tasks` en PostgreSQL con campos como `id`, `nombre`, `descripcion`, `horaInicio`, `horaFin`, `fechaEntrega`, `categoria`, `prioridad` y `estado`[cite: 3, 4].
* **`repository` (`TasksRepository`)**: Interfaz que extiende `JpaRepository<Tasks, Long>` para las operaciones CRUD y consultas sobre PostgreSQL sin escribir SQL manual[cite: 4].
* **`services` (`TasksService`)**: Contiene la lógica de negocio del CRUD, asigna valores por defecto (como el estado inicial de la tarea) y lanza excepciones cuando un recurso no existe.
* **`exception` (`ManejadorDeErrores`)**: Centraliza el manejo de errores y excepciones (como recurso no encontrado o fallos de validación) para responder con mensajes claros.
* **`application.properties`**: Configura la conexión JDBC a PostgreSQL, el comportamiento de JPA/Hibernate y el puerto del servidor (`8080`)[cite: 3, 5].

## Endpoints principales

Ruta base: `http://localhost:8080/api/tasks`[cite: 4, 5]

| Método | Endpoint | Descripción |
| :--- | :--- | :--- |
| `GET` | `/api/tasks` | Lista todas las tareas registradas[cite: 4]. |
| `GET` | `/api/tasks/{id}` | Consulta una tarea específica por su `id`. |
| `POST` | `/api/tasks` | Crea una nueva tarea a partir del cuerpo JSON[cite: 4]. |
| `PUT` | `/api/tasks/{id}` | Actualiza los datos de una tarea existente por su `id`[cite: 4, 5]. |
| `DELETE` | `/api/tasks/{id}` | Elimina una tarea por su `id`[cite: 4, 5]. |[cite: 4, 5]

## Ejecución local

1. Asegúrate de tener **PostgreSQL** corriendo y la base de datos creada[cite: 2, 3].
2. Revisa y ajusta las credenciales de conexión en `src/main/resources/application.properties` (evita subir contraseñas reales al repositorio)[cite: 3, 5].
3. Ejecuta `TasksApiApplication` desde tu IDE o con Maven (`./mvnw spring-boot:run`)[cite: 6].
4. Una vez iniciado el servidor en `http://localhost:8080`, puedes probar los endpoints en Postman, Swagger UI o conectar el frontend habilitando CORS[cite: 5].
