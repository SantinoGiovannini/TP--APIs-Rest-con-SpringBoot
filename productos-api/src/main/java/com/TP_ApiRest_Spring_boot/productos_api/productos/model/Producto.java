package com.TP_ApiRest_Spring_boot.productos_api.productos.model;

import jakarta.persistence.*; // Importa las anotaciones de JPA
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity // Anota la clase como una entidad JPA [cite: 74]
@Data // Anotación de Lombok (incluye Getters, Setters, toString, etc.)
@NoArgsConstructor // Constructor sin argumentos (requerido por JPA)
@AllArgsConstructor // Constructor con todos los argumentos
public class Producto {

    @Id // Marca este campo como la clave primaria [cite: 69, 75]
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Configura la estrategia de generación autoincremental [cite: 69, 75]
    private Long id; // [cite: 69]

    private String nombre; // [cite: 69]
    private String descripcion; // [cite: 70]
    private Double precio; // [cite: 71]
    private Integer stock; // [cite: 72]

    @Enumerated(EnumType.STRING) // Le dice a JPA que guarde el Enum como String (ej: "ROPA") y no como un número
    private Categoria categoria; // [cite: 73]
}