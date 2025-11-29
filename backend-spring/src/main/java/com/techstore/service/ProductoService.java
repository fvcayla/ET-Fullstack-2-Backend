package com.techstore.service;

import com.techstore.model.Producto;
import com.techstore.repository.ProductoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class ProductoService {
    
    @Autowired
    private ProductoRepository productoRepository;
    
    public List<Producto> getAllProductos() {
        return productoRepository.findByActivoTrue();
    }
    
    public Optional<Producto> getProductoById(Long id) {
        return productoRepository.findById(id)
                .filter(Producto::getActivo);
    }
    
    public Producto createProducto(Producto producto) {
        producto.setActivo(true);
        return productoRepository.save(producto);
    }
    
    public Producto updateProducto(Long id, Producto productoDetails) {
        Producto producto = productoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Producto no encontrado"));
        
        producto.setNombre(productoDetails.getNombre());
        producto.setDescripcion(productoDetails.getDescripcion());
        producto.setPrecio(productoDetails.getPrecio());
        producto.setStock(productoDetails.getStock());
        producto.setImagen(productoDetails.getImagen());
        if (productoDetails.getCategoria() != null) {
            producto.setCategoria(productoDetails.getCategoria());
        }
        
        return productoRepository.save(producto);
    }
    
    public void deleteProducto(Long id) {
        Producto producto = productoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Producto no encontrado"));
        producto.setActivo(false);
        productoRepository.save(producto);
    }
    
    public List<Producto> buscarProductos(String query) {
        return productoRepository.buscarProductos(query);
    }
    
    public List<Producto> getProductosByCategoria(Long idCategoria) {
        return productoRepository.findByCategoriaIdCategoria(idCategoria);
    }
    
    public List<Producto> getProductosCriticos(Integer threshold) {
        return productoRepository.findProductosCriticos(threshold);
    }
    
    public List<Producto> getProductosEnOferta(BigDecimal precioMax) {
        return productoRepository.findProductosEnOferta(precioMax);
    }
}


