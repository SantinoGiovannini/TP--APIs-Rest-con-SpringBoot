// Paquete: com.TP_ApiRest_Spring_boot.productos_api.productos.service
// Archivo: ProductoService.java

package com.TP_ApiRest_Spring_boot.productos_api.productos.service;

import com.TP_ApiRest_Spring_boot.productos_api.productos.dto.ActualizarStockDTO;
import com.TP_ApiRest_Spring_boot.productos_api.productos.dto.ProductoDTO;
import com.TP_ApiRest_Spring_boot.productos_api.productos.dto.ProductoResponseDTO;
import com.TP_ApiRest_Spring_boot.productos_api.productos.exception.ProductoNotFoundException;
import com.TP_ApiRest_Spring_boot.productos_api.productos.model.Categoria;
import com.TP_ApiRest_Spring_boot.productos_api.productos.model.Producto;
import com.TP_ApiRest_Spring_boot.productos_api.productos.repository.ProductoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service // [cite: 87]
public class ProductoService {

    private final ProductoRepository productoRepository;

    // Inyectar el repositorio por constructor [cite: 88]
    public ProductoService(ProductoRepository productoRepository) {
        this.productoRepository = productoRepository;
    }

    // --- Métodos de Mapeo (DTO <-> Entidad) ---
    // [cite: 120]

    private ProductoResponseDTO toResponseDTO(Producto producto) {
        ProductoResponseDTO dto = new ProductoResponseDTO();
        dto.setId(producto.getId());
        dto.setNombre(producto.getNombre());
        dto.setDescripcion(producto.getDescripcion());
        dto.setPrecio(producto.getPrecio());
        dto.setStock(producto.getStock());
        dto.setCategoria(producto.getCategoria());
        return dto;
    }

    private Producto toEntity(ProductoDTO dto) {
        Producto producto = new Producto();
        producto.setNombre(dto.getNombre());
        producto.setDescripcion(dto.getDescripcion());
        producto.setPrecio(dto.getPrecio());
        producto.setStock(dto.getStock());
        producto.setCategoria(dto.getCategoria());
        return producto;
    }

    // --- Métodos del CRUD ---

    public List<ProductoResponseDTO> obtenerTodos() { // [cite: 91]
        return productoRepository.findAll()
                .stream()
                .map(this::toResponseDTO)
                .collect(Collectors.toList());
    }

    public ProductoResponseDTO obtenerPorId(Long id) { // [cite: 93]
        Producto producto = productoRepository.findById(id)
                .orElseThrow(() -> new ProductoNotFoundException("Producto no encontrado con ID: " + id)); // [cite: 105]
        return toResponseDTO(producto);
    }

    public List<ProductoResponseDTO> obtenerPorCategoria(Categoria categoria) { // [cite: 94]
        return productoRepository.findByCategoria(categoria)
                .stream()
                .map(this::toResponseDTO)
                .collect(Collectors.toList());
    }

    public ProductoResponseDTO crearProducto(ProductoDTO productoDTO) { // [cite: 90]
        Producto producto = toEntity(productoDTO);
        producto = productoRepository.save(producto);
        return toResponseDTO(producto);
    }

    public ProductoResponseDTO actualizarProducto(Long id, ProductoDTO productoDTO) { // [cite: 95]
        // Valida que el producto exista [cite: 104]
        Producto productoExistente = productoRepository.findById(id)
                .orElseThrow(() -> new ProductoNotFoundException("Producto no encontrado con ID: " + id));

        // Actualizar campos
        productoExistente.setNombre(productoDTO.getNombre());
        productoExistente.setDescripcion(productoDTO.getDescripcion());
        productoExistente.setPrecio(productoDTO.getPrecio());
        productoExistente.setStock(productoDTO.getStock());
        productoExistente.setCategoria(productoDTO.getCategoria());

        Producto productoActualizado = productoRepository.save(productoExistente);
        return toResponseDTO(productoActualizado);
    }

    public ProductoResponseDTO actualizarStock(Long id, ActualizarStockDTO stockDTO) { // [cite: 96]
        Producto productoExistente = productoRepository.findById(id)
                .orElseThrow(() -> new ProductoNotFoundException("Producto no encontrado con ID: " + id));

        productoExistente.setStock(stockDTO.getStock());
        Producto productoActualizado = productoRepository.save(productoExistente);
        return toResponseDTO(productoActualizado);
    }

    public void eliminarProducto(Long id) { // [cite: 103]
        Producto productoExistente = productoRepository.findById(id)
                .orElseThrow(() -> new ProductoNotFoundException("Producto no encontrado con ID: " + id));
        productoRepository.delete(productoExistente);
    }
}