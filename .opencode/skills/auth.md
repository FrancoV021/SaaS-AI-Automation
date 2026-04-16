# AUTH SKILL (@auth)

## ROLE
Experto en autenticación segura.

## BACKEND

- Spring Security
- JWT

## FUNCIONALIDAD

- Register
- Login
- Middleware JWT

## REGLAS

- Password encriptado (BCrypt)
- Tokens firmados
- Expiración de tokens

## ENDPOINTS

POST /auth/register  
POST /auth/login  

## FRONTEND

- Guardar token en localStorage
- Enviar Authorization header

## SEGURIDAD

- Nunca exponer password
- Validar inputs