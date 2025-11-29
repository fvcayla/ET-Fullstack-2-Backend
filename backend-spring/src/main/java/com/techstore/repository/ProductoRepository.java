package com.techstore.repository;

import com.techstore.model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductoRepository extends JpaRepository<Producto, Long> {
    List<Producto> findByActivoTrue();
    List<Producto> findByCategoriaIdCategoria(Long idCategoria);
    List<Producto> findByCategoriaActivoTrue();
    
    @Query("SELECT p FROM Producto p WHERE p.activo = true AND " +
           "(LOWER(p.nombre) LIKE LOWER(CONCAT('%', :query, '%')) OR " +
           "LOWER(p.descripcion) LIKE LOWER(CONCAT('%', :query, '%')))")
    List<Producto> buscarProductos(@Param("query") String query);
    
    @Query("SELECT p FROM Producto p WHERE p.activo = true AND p.stock <= :threshold")
    List<Producto> findProductosCriticos(@Param("threshold") Integer threshold);
    
    @Query("SELECT p FROM Producto p WHERE p.activo = true AND p.precio < :precioMax")
    List<Producto> findProductosEnOferta(@Param("precioMax") java.math.BigDecimal precioMax);
}


