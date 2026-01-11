
🔐 Project Security – Spring Boot + JWT

Proyecto backend desarrollado con Spring Boot y Spring Security que implementa un sistema de autenticación y autorización basado en JWT, siguiendo buenas prácticas y una arquitectura modular pensada para aplicaciones SaaS.

El objetivo principal del proyecto es servir como base sólida y escalable para aplicaciones modernas, desacopladas y stateless, listas para integrarse con un frontend (por ejemplo Angular).

🚀 Características principales

✅ Autenticación con JWT (JSON Web Token)

✅ Registro y login de usuarios

✅ Encriptación de contraseñas con BCrypt

✅ Seguridad stateless (sin sesiones)

✅ Roles y authorities (ROLE_ADMIN, ROLE_USER)

✅ Endpoints públicos y protegidos

✅ Integración con MySQL

✅ Arquitectura modular y ordenada

✅ Compatible con Spring Security 7

🏗️ Arquitectura del proyecto

El proyecto está organizado por responsabilidades para facilitar mantenimiento y escalabilidad:

auth
 ├── controller
 ├── dto
 └── service

security
 ├── config
 ├── filter
 └── jwt

user
 ├── entity
 ├── repository
 └── service


auth: login y registro de usuarios

security: configuración de Spring Security, JWT y filtros

user: entidad usuario, repositorio y lógica asociada

🔑 Flujo de autenticación

El usuario se registra o inicia sesión (/auth/register o /auth/login)

El backend valida las credenciales

Se genera un JWT

El cliente utiliza el token en cada request:

Authorization: Bearer <token>


Los endpoints protegidos validan el token automáticamente

📌 Tecnologías utilizadas

Java 17+

Spring Boot

Spring Security

JWT

Hibernate / JPA

MySQL

Lombok

Maven

🧪 Pruebas

Los endpoints fueron probados utilizando Postman, verificando:

Login y registro exitoso

Generación correcta del token

Acceso permitido a endpoints protegidos con token válido

Bloqueo de acceso sin token o con token inválido

🎯 Objetivo del proyecto

Este proyecto está pensado como:

Base para aplicaciones SaaS

Ejemplo práctico de Spring Security moderno

Punto de partida para integrar con un frontend (Angular, React, etc.)

Referencia para implementar JWT de forma correcta y limpia
