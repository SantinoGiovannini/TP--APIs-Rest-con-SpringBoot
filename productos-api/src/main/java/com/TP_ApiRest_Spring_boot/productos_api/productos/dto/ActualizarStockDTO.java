package com.TP_ApiRest_Spring_boot.productos_api.productos.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
@Schema(description = "DTO para la actualización parcial (PATCH) del stock") // [cite: 181]
public class ActualizarStockDTO {

    @Schema(description = "El nuevo valor total del stock", example = "75")
    @NotNull(message = "El stock no puede ser nulo")
    @Min(value = 0, message = "El stock no puede ser negativo")
    private Integer stock;
}