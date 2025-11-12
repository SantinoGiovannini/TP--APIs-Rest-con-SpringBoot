
# 📦 API REST para Gestión de Productos

[![Java](https://img.shields.io/badge/Java-17-blue.svg?style=for-the-badge&logo=java&logoColor=white)](https://www.oracle.com/java/technologies/javase/jdk17-archive-downloads.html)
[![Spring Boot](https://img.shields.io/badge/Spring_Boot-3.x-green.svg?style=for-the-badge&logo=spring&logoColor=white)](https://spring.io/projects/spring-boot)
[![Swagger](https://img.shields.io/badge/Swagger-OpenAPI-85EA2D.svg?style=for-the-badge&logo=swagger&logoColor=black)](https://swagger.io/)
[![H2 Database](https://img.shields.io/badge/H2_Database-En_Memoria-red.svg?style=for-the-badge&logo=h2&logoColor=white)](https://www.h2database.com/html/main.html)

---

Este proyecto es el Trabajo Práctico (TP) de la materia **Programación III**, dictada en la Tecnicatura Universitaria en Programación de la UTN.

* **Autor:** Gustavo Santino Giovannini
* **Legajo:** 49053

---

## 📋 Tabla de Contenidos

1. [Descripción del proyecto](#-descripción-del-proyecto)
2. [Arquitectura y Características](#-arquitectura-y-características)
3. [Tecnologías utilizadas](#-tecnologías-utilizadas)
4. [Instrucciones para clonar y ejecutar](#-instrucciones-para-clonar-y-ejecutar)
5. [URLs de Acceso](#-urls-de-acceso)
6. [Tabla de Endpoints](#-tabla-de-endpoints)
7. [Licencia](#-licencia)

---

## 📝 Descripción del proyecto

El objetivo de este trabajo es desarrollar una **API REST completa para la gestión de productos** de un sistema de e-commerce básico.

La API permite realizar operaciones CRUD (Crear, Leer, Actualizar y Eliminar) sobre la entidad `Producto`, aplicando una arquitectura profesional, validaciones de datos y persistencia.

### 👁️ Vista Previa de la Documentación (Swagger UI)

Explora y prueba la API interactivamente desde el navegador.

![Captura de Swagger UI](https://i.imgur.com/EjR3WnQ.gif)

---

## 🏗️ Arquitectura y Características

Este proyecto implementa una arquitectura en capas limpia para una clara separación de responsabilidades:

![Diagrama de Arquitectura en Capas](https://i.imgur.com/C0wR4mY.png)

* **Controllers:** Capa de presentación (API) que maneja las peticiones HTTP y respuestas.
* **Services:** Capa de negocio donde reside toda la lógica principal de la aplicación.
* **Repositories:** Capa de acceso a datos, utilizando **Spring Data JPA** para interactuar con la base de datos.
* **DTOs (Data Transfer Objects):** Se utilizan DTOs para la comunicación entre el cliente y la API, implementando **Bean Validation** para asegurar la integridad de los datos de entrada.
* **Manejo de Excepciones Global:** Se utiliza `@ControllerAdvice` para centralizar y gestionar las excepciones de la aplicación, devolviendo respuestas de error claras y consistentes.
* **Documentación de API:** La API se encuentra documentada interactivamente con **Springdoc (Swagger/OpenAPI)**.

---

## 🛠️ Tecnologías utilizadas

* **Java 17**
* **Spring Boot 3.x**
* **Gradle**
* **Spring Web** (para controladores REST)
* **Spring Data JPA** (para persistencia)
* **H2 Database** (Base de datos en memoria)
* **Spring Validation** (para validaciones de DTOs)
* **Lombok** (para reducir código boilerplate)
* **Springdoc OpenAPI (Swagger)** (para documentación de la API)

---

## 🚀 Instrucciones para clonar y ejecutar

Sigue estos pasos para levantar el proyecto localmente.

1.  **Clonar el repositorio:**
    ```sh
    git clone [https://github.com/tu-usuario/tu-repositorio.git](https://github.com/tu-usuario/tu-repositorio.git)
    ```

2.  **Navegar al directorio del proyecto:**
    ```sh
    cd productos-api
    ```

3.  **Ejecutar la aplicación con el wrapper de Gradle:**
    (No necesitas tener Gradle instalado, el wrapper lo gestiona)

    En Windows:
    ```sh
    .\gradlew.bat bootRun
    ```
    En macOS/Linux:
    ```sh
    ./gradlew bootRun
    ```

4.  La aplicación se iniciará y estará disponible en `http://localhost:8080`.

---

## 📌 URLs de Acceso

Una vez que la aplicación esté en ejecución, puedes acceder a:

* **Documentación (Swagger UI):** `http://localhost:8080/swagger-ui/index.html`
* **Consola H2 (Base de Datos):** `http://localhost:8080/h2-console`
    * **Importante:** Para conectar, asegúrate de usar la siguiente URL en el campo "JDBC URL":
    * `jdbc:h2:mem:testdb`
    
    ![Captura de la Consola H2](https://i.imgur.com/D4sT0xN.png)

---

## 🗺️ Tabla de Endpoints

La API expone los siguientes endpoints para la gestión de productos:

| Método | Ruta | Descripción |
| :--- | :--- | :--- |
| `GET` | `/api/productos` | Lista todos los productos existentes. |
| `GET` | `/api/productos/{id}` | Obtiene un producto específico por su ID. |
| `GET` | `/api/productos/categoria/{categoria}` | Filtra y lista todos los productos de una categoría. |
| `POST` | `/api/productos` | Crea un nuevo producto. (Recibe un `ProductoDTO`). |
| `PUT` | `/api/productos/{id}` | Actualiza un producto completo por su ID. |
| `PATCH`| `/api/productos/{id}/stock` | Actualiza únicamente el stock de un producto. |
| `DELETE`| `/api/productos/{id}` | Elimina un producto por su ID. |
