# 📦 Sistema de Gestión de Inventario - Spring Boot

API REST desarrollada con **Java y Spring Boot** para gestionar un inventario de productos, permitiendo registrar ingresos y salidas de stock mediante movimientos controlados por reglas de negocio.

El objetivo del proyecto es simular un sistema real de backend con arquitectura en capas y validaciones antes de impactar el stock.

---

## 🚀 Funcionalidades

- Gestión de productos.
- Registro de movimientos de inventario.
- Ingreso y egreso de stock.
- Actualización de stock automática.
- Validaciones de negocio:
  - Control de stock disponible.
  - Producto no vencido.
  - Fechas válidas.
- Listado de movimientos.
- Arquitectura en capas (Controller, Service, Repository, DTO).

---

## 🛠️ Tecnologías

- Java 17  
- Spring Boot  
- Maven  
- API REST  
- Postman  

---

## 🏗️ Arquitectura

El proyecto sigue una estructura por capas:

- **Controller** → recibe las peticiones HTTP.
- **Service** → maneja la lógica de negocio.
- **Repository** → acceso a datos en memoria.
- **DTO** → transporte de datos.
- **Criterios** → reglas de validación de movimientos.

---

## 📌 Endpoints

### 📦 Productos
---

## 🛣️ Roadmap / Evolución del proyecto

Este proyecto continuará evolucionando con nuevas funcionalidades y mejoras técnicas:

- Integración con **Spring Data JPA**.
- Persistencia en **MySQL**.
- Testing unitario con **JUnit y Mockito**.
- Endpoints de métricas:
  - Productos más vendidos.
  - Productos con bajo stock.
- Alertas de productos próximos a vencer.
- Control de stock mínimo.
- Paginación y filtros.
- Manejo de excepciones global.
- DTOs de respuesta.
- Autenticación básica por roles.

El objetivo es convertir este sistema en una API más robusta, cercana a un entorno productivo real.

