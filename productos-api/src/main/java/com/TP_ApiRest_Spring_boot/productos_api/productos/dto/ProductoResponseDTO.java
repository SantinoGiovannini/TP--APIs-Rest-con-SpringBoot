package com.TP_ApiRest_Spring_boot.productos_api.productos.dto;

import com.TP_ApiRest_Spring_boot.productos_api.productos.model.Categoria;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@Schema(description = "DTO para respuestas (incluye ID del producto)") // [cite: 181]
public class ProductoResponseDTO {

    @Schema(description = "ID único del producto", example = "1")
    private Long id;

    @Schema(description = "Nombre del producto", example = "Teclado Mecánico")
    private String nombre;

    @Schema(description = "Descripción detallada del producto", example = "Teclado con switches Cherry MX")
    private String descripcion;

    @Schema(description = "Precio unitario del producto", example = "89.99")
    private Double precio;

    @Schema(description = "Stock disponible del producto", example = "50")
    private Integer stock;

    @Schema(description = "Categoría del producto", example = "ELECTRONICA")
    private Categoria categoria;
}