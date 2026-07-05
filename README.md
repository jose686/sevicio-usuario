# 🛡️ Servicio de Usuarios

## 📝 Descripción del Módulo
Este módulo es el **motor central de gestión de identidades, roles y autenticación** de la plataforma. Ha sido diseñado como una pieza clave e independiente que se encarga de resguardar el acceso al sistema, gestionar los perfiles de usuario y asignar los roles correspondientes, asegurando así que cada interacción en el ecosistema esté debidamente autorizada y protegida mediante tokens de seguridad (JWT).

---

## 🛠️ Stack y Dependencias
El servicio está construido sobre las siguientes tecnologías y herramientas clave, extraídas de nuestro `pom.xml`:

*   **Lenguaje:** Java 21
*   **Framework Principal:** Spring Boot 4.0.6
*   **Capa Web y API:** Spring Boot Starter WebMVC
*   **Seguridad y Autenticación:** 
    * Spring Boot Starter Security
    * JSON Web Token (JJWT - `io.jsonwebtoken` v0.12.5)
*   **Persistencia de Datos:** 
    * Spring Boot Starter Data JPA
    * Driver MySQL Connector/J
*   **Utilidades y Herramientas:** 
    * Lombok (Reducción de código boilerplate)
    * Spring Boot DevTools (Hot-reloading para desarrollo)
    * Spring Boot Starter Validation (Validación robusta de DTOs)

---

## 🧩 Arquitectura Modular
Este servicio está diseñado bajo un enfoque arquitectónico limpio para ser **completamente modular y desacoplado**. La separación estricta en capas (`controlador`, `servicios`, `modelo`, `repositorio` y `dto`) garantiza que este módulo de usuarios pueda evolucionar, escalarse o mantenerse de manera independiente, encajando a la perfección como un microservicio autónomo dentro de un ecosistema modular mucho mayor.

---

## 🗺️ Mapa de Endpoints / Rutas

A continuación, se detalla el enrutamiento implementado en nuestros controladores para el acceso y gestión:

| Controlador | Método HTTP | Ruta | Propósito |
| :--- | :---: | :--- | :--- |
| **AuthController** | `POST` | `/auth/register` | Registro de nuevos usuarios en el sistema. |
| **AuthController** | `POST` | `/auth/login` | Autenticación de credenciales y generación de JWT. |
| **AuthController** | `PUT` | `/auth/update-email` | Actualizar el correo electrónico del usuario autenticado. |
| **AuthController** | `PUT` | `/auth/{id}` | Edición de los datos de un usuario existente (Administrador). |
| **UserController** | `GET` | `/api/usuarios` | Consulta y listado de todos los perfiles de usuario. |
| **UserController** | `POST` | `/api/usuarios` | Creación de un usuario estándar. |
| **UserController** | `POST` | `/api/usuarios/crear-personal`| Creación de un usuario con permisos de administrador/personal. |
| **UserController** | `PUT` | `/api/usuarios/{id}` | Actualización general de datos de un perfil. |
| **UserController** | `DELETE`| `/api/usuarios/{id}` | Eliminación de un perfil de usuario. |
| **RolesController**| `GET` | `/api/tiposUsuario` | Consulta del listado de roles de sistema disponibles. |
| **RolesController**| `POST` | `/api/tiposUsuario` | Creación de nuevos tipos de roles. |
| **RolesController**| `DELETE`| `/api/tiposUsuario/{id}` | Eliminación de un rol existente. |
| **TestController** | `GET` | `/api/me` | Retorna los detalles de la identidad del usuario autenticado. |

---

## 🧪 Estrategia de Tests (WebMvcTest & Mockito)

Hemos blindado este servicio estableciendo una estrategia de testing robusta enfocada en la fiabilidad de nuestros endpoints:

*   **Aislamiento Total de la Capa Web:** Implementamos `@WebMvcTest` para someter a prueba únicamente el comportamiento de los Controladores. Esto nos permite simular peticiones HTTP entrantes y validar respuestas, códigos de estado y serialización sin tener que cargar la aplicación por completo.
*   **Simulación con Mockito:** Con el uso intensivo de `@MockBean` (y/o `@MockitoBean`), emulamos por completo el comportamiento de nuestras clases de Servicio (`@Service`). Esto logra aislar a la perfección las pruebas de la capa web respecto de la lógica de negocio y la base de datos, evitando efectos secundarios.
*   **Velocidad de Ejecución Excepcional:** Al simular los servicios internos y no levantar el contexto completo de Spring Boot ni conexiones a la base de datos, la suite de pruebas se ejecuta de forma casi instantánea. Esto optimiza el ciclo de desarrollo y garantiza un feedback continuo e inmediato.

---

## 🚀 Instrucciones de Ejecución

Para iniciar el entorno localmente o ejecutar la suite de pruebas, abre tu terminal en la raíz del proyecto y utiliza los comandos provistos por el wrapper de Maven (`mvnw`):

**Arrancar el servicio:**
```bash
./mvnw spring-boot:run
```

**Ejecutar la suite de pruebas:**
```bash
./mvnw test
```
