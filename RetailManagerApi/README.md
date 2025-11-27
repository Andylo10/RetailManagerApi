RetailManager API – Backend desarrollado con Spring Boot y PostgreSQL. Este sistema ofrece una API para administrar una cadena de tiendas, incluyendo control de locales, catálogo de artículos, registro de transacciones con varios ítems y generación de informes como ventas por local y productos con mayor demanda. Utiliza tecnologías como Spring Boot, Spring Data JPA, PostgreSQL, Lombok y Maven.

Requerimientos: Java 17, PostgreSQL o Docker, Maven 3.8+ y Postman opcional.

Configuración de PostgreSQL:
Para instalación local:
CREATE DATABASE retail_manager_db;

Para usar Docker:
docker run --name pg-retail -e POSTGRES_PASSWORD=admin -e POSTGRES_DB=retail_manager_db -p 5432:5432 -d postgres:15

Principales endpoints:
/api/v1/stores
/api/v1/items
/api/v1/transactions
/api/v1/reports/store-sales
/api/v1/reports/best-items
