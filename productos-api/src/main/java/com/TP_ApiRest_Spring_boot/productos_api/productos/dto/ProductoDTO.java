package com.TP_ApiRest_Spring_boot.productos_api.productos.dto;

import com.TP_ApiRest_Spring_boot.productos_api.productos.model.Categoria;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import lombok.Data;

@Data
@Schema(description = "DTO para crear o actualizar un producto (sin ID)") // [cite: 181]
public class ProductoDTO {

    @Schema(description = "Nombre del producto", example = "Teclado Mecánico") // [cite: 181]
    @NotBlank(message = "El nombre no puede estar vacío")
    @Size(min = 3, max = 100, message = "El nombre debe tener entre 3 y 100 caracteres")
    private String nombre;

    @Schema(description = "Descripción detallada del producto", example = "Teclado con switches Cherry MX")
    @Size(max = 500, message = "La descripción no puede superar los 500 caracteres")
    private String descripcion;

    @Schema(description = "Precio unitario del producto", example = "89.99")
    @NotNull(message = "El precio no puede ser nulo")
    @Min(value = 1, message = "El precio debe ser como mínimo 1")
    private Double precio;

    @Schema(description = "Stock disponible del producto", example = "50")
    @NotNull(message = "El stock no puede ser nulo")
    @Min(value = 0, message = "El stock no puede ser negativo")
    private Integer stock;

    @Schema(description = "Categoría del producto", example = "ELECTRONICA")
    @NotNull(message = "La categoría no puede ser nula")
    private Categoria categoria;
}