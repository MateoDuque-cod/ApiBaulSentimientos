# AI Agent Instructions for Baul de los Sentimientos API

This is a Spring Boot API project for "Baúl de los Sentimientos" with JWT authentication, role-based access control, and a layered architecture.

## Project Structure

- Core packages:
  - `usuarios`: User management and authentication
  - `security`: JWT and security configuration
  - `compras`: Purchase management (in development)

### Key Architecture Patterns

1. **Layered Architecture**
   - `entities`: JPA entities with Lombok annotations
   - `dto`: Data transfer objects for request/response
   - `repository`: Spring Data JPA repositories
   - `service`: Business logic with `@Transactional` annotations
   - `controller`: REST endpoints with Swagger documentation

2. **Security Implementation**
   - JWT-based authentication using `spring-security`
   - Role-based access (`ADMIN`, `EMPLEADO`)
   - Token validation through `JwtRequestFilter`
   - Security config in `SecurityConfig.java`

3. **Database Relationships**
   - Lazy loading default for `@OneToMany` relationships
   - `@JsonIgnore` on password fields and sensitive relations
   - Example: `Usuario` <-> `UsuarioRol` <-> `Rol` relationships

## Common Tasks

### Build and Run
```bash
./gradlew clean build
./gradlew bootRun
```

### Authentication Flow
1. Login at `/auth/iniciar-sesion` with username/password
2. Use returned JWT token in `Authorization: Bearer <token>` header

### Working with DTOs
- Always use DTO pattern for API responses
- Map entities to DTOs in service layer
- Example pattern: `UsuarioResponseDto.fromEntity(usuario)`

### Database Access Best Practices
- Use `@Transactional` for methods that modify data
- Initialize lazy relationships within the transaction
- Example query: `findByNombreUsuarioWithRoles` with fetch join

## Common Issues

1. **LazyInitializationException**
   - Ensure `@Transactional` on service methods accessing relations
   - Use fetch joins for required relationships
   - Don't access lazy relations in DTOs outside transaction

2. **Security**
   - Protected endpoints require `Bearer` token
   - ADMIN role required for `/usuarios/**` endpoints
   - Check `SecurityConfig.java` for route protection

## Package Review Guidelines

### Entity Layer (`entities`)
- **Relationship Annotations**
  - Always specify fetch type explicitly: `@OneToMany(fetch = FetchType.LAZY)`
  - Default to `LAZY` fetching unless performance testing shows otherwise
  - Use `@JsonIgnore` or `@JsonIgnoreProperties` to prevent circular references
  - Example from `Usuario.java`:
    ```java
    @OneToMany(mappedBy = "usuario", fetch = FetchType.LAZY)
    @JsonIgnoreProperties("usuario")
    private List<UsuarioRol> usuarioRoles;
    ```

### Repository Layer (`repository`)
- **Fetching Related Entities**
  - Use `@Query` with `JOIN FETCH` for loading related entities
  - Create dedicated methods for fetching with relationships
  - Example from `UsuarioRepository.java`:
    ```java
    @Query("select us from Usuario us left join fetch us.usuarioRoles " +
           "ur left join fetch ur.rol where us.nombreUsuario = :nombreUsuario")
    Optional<Usuario> findByNombreUsuarioWithRoles(@Param("nombreUsuario") String nombreUsuario);
    ```

### Service Layer (`service`)
- **Transaction Management**
  - Always use `@Transactional` for methods that modify data
  - Choose read-only when possible: `@Transactional(readOnly = true)`
  - Consider transaction isolation level for concurrent operations

### Controller Layer (`controller`)
- **Response Formatting**
  - Always return DTOs, never entities directly
  - Use consistent response structures via `ResponseEntity<T>`
  - Document API endpoints with Swagger annotations

## Project Conventions

1. **Error Handling**
   - Use `GlobalExceptionHandler` for consistent error responses
   - Return `ErrorResponse` DTOs with standardized format
   - HTTP status codes: 401 (unauthorized), 403 (forbidden), etc.

2. **API Documentation**
   - Swagger annotations on API interfaces
   - Document responses, error cases
   - Example: See `UsuarioAPI.java` interface

3. **Environment Configuration**
   - Application properties in `application.properties`
   - JWT configuration via `clave.jwt` property
   - Database configuration through standard Spring properties

## Key Files Reference

- `SecurityConfig.java`: Security configuration and route protection
- `JwtRequestFilter.java`: JWT validation and authentication
- `GlobalExceptionHandler.java`: Centralized error handling
- `UsuarioController.java`: Example of controller implementation with DTOs

## LazyInitializationException Investigation

### Descripción General

El error `LazyInitializationException` ocurre cuando se intenta acceder a una relación configurada como `LAZY` fuera del contexto de una sesión de Hibernate activa (es decir, fuera de una transacción). Este problema es común en arquitecturas en capas donde los DTOs acceden a relaciones perezosas después de que la transacción ha finalizado.

### Causas Potenciales Identificadas

#### 1. Anotaciones de Relación en Entidades

- **Uso correcto de LAZY:** Las entidades usan `fetch = FetchType.LAZY` en relaciones como `@OneToMany` y `@ManyToOne`, lo cual es correcto para evitar cargas innecesarias.
- **Problema:** Si los servicios o DTOs acceden a estas relaciones fuera de una transacción, se produce el error.
- **Ejemplo típico:**
  ```java
  // Usuario.java
  @OneToMany(mappedBy = "usuario", fetch = FetchType.LAZY)
  @JsonIgnoreProperties("usuario")
  private List<UsuarioRol> usuarioRoles;
  ```

#### 2. Métodos de Servicio y @Transactional

- **Falta de @Transactional:** Algunos métodos de servicio que acceden a relaciones perezosas no están anotados con `@Transactional`, o la anotación está mal ubicada (por ejemplo, en el controlador en vez del servicio).
- **Recomendación:** Todos los métodos de servicio que acceden a relaciones perezosas deben estar anotados con `@Transactional` (preferiblemente en el servicio, no en el controlador).
- **Ejemplo de corrección:**
  ```java
  // UsuarioService.java
  @Transactional(readOnly = true)
  public Usuario obtenerUsuarioConRoles(Long id) {
      // ...acceso a relaciones perezosas...
  }
  ```

#### 3. Acceso a Relaciones LAZY en DTOs

- **Problema:** Los DTOs intentan acceder a relaciones perezosas después de que la transacción ha finalizado, por ejemplo, en el mapeo de entidad a DTO fuera del servicio.
- **Solución:** Realizar el mapeo de entidad a DTO dentro del método de servicio, asegurando que la transacción esté activa.
- **Ejemplo de corrección:**
  ```java
  // UsuarioService.java
  @Transactional(readOnly = true)
  public UsuarioResponseDto obtenerUsuarioDto(Long id) {
      Usuario usuario = usuarioRepository.findById(id).orElseThrow(...);
      return UsuarioResponseDto.fromEntity(usuario); // El mapeo ocurre dentro de la transacción
  }
  ```

#### 4. Métodos de Repositorio sin JOIN FETCH

- **Problema:** Los métodos de repositorio que recuperan entidades con relaciones perezosas no usan `JOIN FETCH`, lo que provoca que las relaciones no se inicialicen.
- **Solución:** Usar consultas con `JOIN FETCH` para inicializar relaciones necesarias.
- **Ejemplo:**
  ```java
  // UsuarioRepository.java
  @Query("select us from Usuario us left join fetch us.usuarioRoles ur left join fetch ur.rol where us.nombreUsuario = :nombreUsuario")
  Optional<Usuario> findByNombreUsuarioWithRoles(@Param("nombreUsuario") String nombreUsuario);
  ```

### Recomendaciones Específicas

1. **Revisar todos los métodos de servicio** que acceden a relaciones perezosas y asegurarse de que tengan la anotación `@Transactional`.
2. **Realizar el mapeo de entidades a DTOs dentro de los métodos de servicio** y no en los controladores.
3. **Agregar métodos de repositorio con `JOIN FETCH`** para cargar relaciones necesarias en una sola consulta.
4. **Evitar exponer entidades directamente** en los controladores; siempre usar DTOs.
5. **Verificar que los DTOs no accedan a relaciones perezosas fuera de la transacción.**

### Ejemplo de Corrección en el Servicio

```java
// UsuarioService.java
@Transactional(readOnly = true)
public UsuarioResponseDto obtenerUsuarioPorId(Long id) {
    Usuario usuario = usuarioRepository.findByIdWithRoles(id)
        .orElseThrow(() -> new NotFoundException("Usuario no encontrado"));
    return UsuarioResponseDto.fromEntity(usuario);
}
```

### Referencias a Archivos Clave

- `entities/Usuario.java`: Verificar anotaciones de relaciones y uso de `@JsonIgnoreProperties`.
- `repository/UsuarioRepository.java`: Confirmar uso de `JOIN FETCH` en métodos que recuperan relaciones.
- `service/UsuarioService.java`: Asegurar uso de `@Transactional` y mapeo a DTOs dentro de la transacción.
- `controller/UsuarioController.java`: No acceder a relaciones perezosas ni mapear entidades a DTOs aquí.

---

Si se siguen estas recomendaciones, se reducirá significativamente la aparición de `LazyInitializationException` en los endpoints de la API.