# EcoCamping

## Descripcion
Sistema de gestion de arriendos de carpas y sacos de dormir.

## Tecnologias
- Java 21
- JavaFX
- Maven
- MySQL
- JDBC
- Git y GitHub

## Arquitectura
- Modelo orientado a objetos.
- Modelo Vista Controlador (MVC).
- Patron DAO y Repository.

## Instalacion
1. Ejecutar el script scripts/ecocamping.sql en MySQL.
2. Configurar la variable de entorno MYSQL_CLAVE.
3. Ejecutar mvnw.cmd clean javafx:run.

## Estados del arriendo
Reservado, Arrendado y Devuelto.

Los arriendos devueltos no pueden editarse ni eliminarse.