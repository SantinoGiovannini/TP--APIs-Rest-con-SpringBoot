// Paquete: com.TP_ApiRest_Spring_boot.productos_api.productos.exception
// Archivo: ProductoNotFoundException.java

package com.TP_ApiRest_Spring_boot.productos_api.productos.exception;

// Esta será una excepción "unchecked"
public class ProductoNotFoundException extends RuntimeException { // [cite: 145]

    public ProductoNotFoundException(String message) {
        super(message);
    }
}