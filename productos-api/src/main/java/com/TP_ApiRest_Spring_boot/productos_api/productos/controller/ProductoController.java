package com.TP_ApiRest_Spring_boot.productos_api.productos.controller;

import com.TP_ApiRest_Spring_boot.productos_api.productos.dto.ActualizarStockDTO;
import com.TP_ApiRest_Spring_boot.productos_api.productos.dto.ProductoDTO;
import com.TP_ApiRest_Spring_boot.productos_api.productos.dto.ProductoResponseDTO;
import com.TP_ApiRest_Spring_boot.productos_api.productos.model.Categoria;
import com.TP_ApiRest_Spring_boot.productos_api.productos.service.ProductoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/productos")
@Tag(name = "Gestión de Productos", description = "API para gestionar productos") // [cite: 177]
public class ProductoController {

    private final ProductoService productoService;

    public ProductoController(ProductoService productoService) {
        this.productoService = productoService;
    }

    @Operation(summary = "Listar todos los productos") // [cite: 178]
    @ApiResponse(responseCode = "200", description = "Lista de productos obtenida") // [cite: 179]
    @GetMapping
    public ResponseEntity<List<ProductoResponseDTO>> obtenerTodos() {
        return ResponseEntity.ok(productoService.obtenerTodos());
    }

    @Operation(summary = "Obtener un producto por su ID")
    @ApiResponses(value = { // [cite: 179]
            @ApiResponse(responseCode = "200", description = "Producto encontrado"),
            @ApiResponse(responseCode = "404", description = "Producto no encontrado (ID no existe)")
    })
    @GetMapping("/{id}")
    public ResponseEntity<ProductoResponseDTO> obtenerPorId(@PathVariable Long id) {
        return ResponseEntity.ok(productoService.obtenerPorId(id));
    }

    @Operation(summary = "Filtrar productos por categoría")
    @ApiResponse(responseCode = "200", description = "Lista de productos filtrada")
    @GetMapping("/categoria/{categoria}")
    public ResponseEntity<List<ProductoResponseDTO>> obtenerPorCategoria(@PathVariable Categoria categoria) {
        return ResponseEntity.ok(productoService.obtenerPorCategoria(categoria));
    }

    @Operation(summary = "Crear un nuevo producto")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Producto creado exitosamente"), // [cite: 179]
            @ApiResponse(responseCode = "400", description = "Datos de entrada inválidos (errores de validación)")
    })
    @PostMapping
    public ResponseEntity<ProductoResponseDTO> crearProducto(@Valid @RequestBody ProductoDTO productoDTO) {
        ProductoResponseDTO productoCreado = productoService.crearProducto(productoDTO);
        return new ResponseEntity<>(productoCreado, HttpStatus.CREATED);
    }

    @Operation(summary = "Actualizar un producto completo por ID (PUT)")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Producto actualizado exitosamente"),
            @ApiResponse(responseCode = "404", description = "Producto no encontrado (ID no existe)"),
            @ApiResponse(responseCode = "400", description = "Datos de entrada inválidos (errores de validación)")
    })
    @PutMapping("/{id}")
    public ResponseEntity<ProductoResponseDTO> actualizarProducto(@PathVariable Long id, @Valid @RequestBody ProductoDTO productoDTO) {
        return ResponseEntity.ok(productoService.actualizarProducto(id, productoDTO));
    }

    @Operation(summary = "Actualizar solo el stock de un producto (PATCH)")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Stock actualizado exitosamente"),
            @ApiResponse(responseCode = "404", description = "Producto no encontrado (ID no existe)"),
            @ApiResponse(responseCode = "400", description = "Datos de entrada inválidos (stock negativo)")
    })
    @PatchMapping("/{id}/stock")
    public ResponseEntity<ProductoResponseDTO> actualizarStock(@PathVariable Long id, @Valid @RequestBody ActualizarStockDTO stockDTO) {
        return ResponseEntity.ok(productoService.actualizarStock(id, stockDTO));
    }

    @Operation(summary = "Eliminar un producto por ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Producto eliminado exitosamente (No Content)"),
            @ApiResponse(responseCode = "404", description = "Producto no encontrado (ID no existe)")
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarProducto(@PathVariable Long id) {
        productoService.eliminarProducto(id);
        return ResponseEntity.noContent().build();
    }
}