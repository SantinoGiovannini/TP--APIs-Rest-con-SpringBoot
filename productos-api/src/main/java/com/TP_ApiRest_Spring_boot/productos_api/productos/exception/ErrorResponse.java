

package com.TP_ApiRest_Spring_boot.productos_api.productos.exception;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ErrorResponse { // [cite: 147]
    private LocalDateTime timestamp; // [cite: 149]
    private int status; // [cite: 150]
    private String error; // [cite: 155]
    private String path; // [cite: 156]
}