// Paquete: com.TP_ApiRest_Spring_boot.productos_api.productos.repository
package com.TP_ApiRest_Spring_boot.productos_api.productos.repository;

// Asegúrate de que estos imports existan
import com.TP_ApiRest_Spring_boot.productos_api.productos.model.Categoria;
import com.TP_ApiRest_Spring_boot.productos_api.productos.model.Producto;
//
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
// FÍJATE AQUÍ: NO LLEVA <Producto, Categoria>
public interface ProductoRepository extends JpaRepository<Producto, Long> {

    // Método personalizado para buscar por categoría
    List<Producto> findByCategoria(Categoria categoria);
}