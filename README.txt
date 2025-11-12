# API REST para Gestión de Productos - Programación III

Este proyecto es el Trabajo Práctico (TP) de la materia **Programación III**, dictada en la Tecnicatura Universitaria en Programación de la UTN.

* **Nombre:** Gustavo Santino Giovannini
* **Legajo:** 49053

---

## 📝 Descripción del proyecto

El objetivo de este trabajo es desarrollar una **API REST completa para la gestión de productos** de un sistema de e-commerce básico.

La API permite realizar operaciones CRUD (Crear, Leer, Actualizar y Eliminar) sobre la entidad `Producto`, aplicando una arquitectura profesional en capas (Controller, Service, Repository), implementando validaciones de datos (Bean Validation), un manejo de excepciones global (`@ControllerAdvice`) y persistencia de datos utilizando Spring Data JPA.

Finalmente, la API se encuentra documentada interactivamente con **Swagger (OpenAPI)**.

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
    git clone [URL-DE-TU-REPOSITORIO-GITHUB]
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

---

## 📸 Pruebas y Evidencia (Capturas de Pantalla)

A continuación, se adjuntan las capturas de pantalla requeridas por la consigna, demostrando el correcto funcionamiento de la API.

### 1. Documentación Completa en Swagger UI
*(Aquí pega tu captura de pantalla de la página principal de Swagger UI donde se ven todos los endpoints)*
`[IMAGEN-SWAGGER-UI.png]`

### 2. Prueba Exitosa de POST (Creando Producto)
*(Aquí pega tu captura de Swagger mostrando una ejecución de POST con respuesta 201)*
`[IMAGEN-POST-201.png]`

### 3. Prueba de GET (Listando Productos)
*(Aquí pega tu captura de Swagger mostrando la ejecución del GET general)*
`[IMAGEN-GET-LISTADO.png]`

### 4. Prueba de Error 404 (Producto No Encontrado)
*(Aquí pega tu captura de Swagger intentando buscar un ID que no existe)*
`[IMAGEN-GET-404.png]`

### 5. Prueba de Error 400 (Validación)
*(Aquí pega tu captura de Swagger intentando crear un producto con datos inválidos, ej: precio negativo)*
`[IMAGEN-POST-400.png]`

### 6. Consola H2 con Datos Persistidos
*(Aquí pega tu captura de la consola H2 después de un `SELECT * FROM PRODUCTO`)*
`[IMAGEN-H2-DATOS.png]`

---