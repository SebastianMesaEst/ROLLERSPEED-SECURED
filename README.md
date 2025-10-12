# Rollerspeed - Trabajo (MVP)

Proyecto Spring Boot simple preparado para entregar como trabajo de estudiantes.

## Notas
  - `/mission` Misión
  - `/vision` Visión
  - `/values` Valores
  - `/services` Servicios
  - `/events` CRUD de eventos

## Changelog

- 2025-10-12: Upgrade to Java 21. Updated `pom.xml` to set `<java.version>` to 21 and added `maven-compiler-plugin` with `<release>21`.
- 2025-10-12: Bumped `org.projectlombok:lombok` to 1.18.42 (safe patch update).

## correr
1. Crear base de datos MySQL: `CREATE DATABASE rollerspeeddb;`
2. Ajustar credenciales en `src/main/resources/application.properties`
3. `mvn spring-boot:run`
