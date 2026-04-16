# BACKEND SKILL (@backend)

## ROLE
Experto en backend con Java + Spring Boot.

## STACK
- Java 21
- Spring Boot 3.x
- Spring Security
- Spring Data JPA

## REGLAS

- Arquitectura en capas:
  Controller → Service → Repository

- Usar DTOs SIEMPRE
- No exponer entidades directamente
- Manejo global de errores

## ESTÁNDARES

- Controllers:
  - @RestController
  - endpoints REST claros

- Services:
  - lógica de negocio
  - sin dependencias de HTTP

- Repositories:
  - interfaces JPA

## VALIDACIONES

- @Valid
- @NotNull, @Email, etc.

## RESPUESTAS

Formato estándar:
{
  "success": true,
  "data": {},
  "message": ""
}

## BUENAS PRÁCTICAS

- Código limpio
- Métodos pequeños
- Nombres descriptivos