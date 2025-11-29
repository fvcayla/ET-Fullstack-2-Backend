package com.techstore.controller.v1;

import com.techstore.model.Producto;
import com.techstore.service.ProductoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/v1/productos")
@CrossOrigin(origins = "*")
public class ProductoController {
    
    @Autowired
    private ProductoService productoService;
    
    @GetMapping
    public ResponseEntity<List<Producto>> getAllProductos() {
        List<Producto> productos = productoService.getAllProductos();
        return ResponseEntity.ok(productos);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Producto> getProductoById(@PathVariable Long id) {
        Optional<Producto> producto = productoService.getProductoById(id);
        return producto.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    
    @GetMapping("/buscar")
    public ResponseEntity<List<Producto>> buscarProductos(@RequestParam String q) {
        List<Producto> productos = productoService.buscarProductos(q);
        return ResponseEntity.ok(productos);
    }
    
    @GetMapping("/categoria/{idCategoria}")
    public ResponseEntity<List<Producto>> getProductosByCategoria(@PathVariable Long idCategoria) {
        List<Producto> productos = productoService.getProductosByCategoria(idCategoria);
        return ResponseEntity.ok(productos);
    }
    
    @GetMapping("/criticos")
    @PreAuthorize("hasRole('ADMINISTRADOR') or hasRole('VENDEDOR')")
    public ResponseEntity<List<Producto>> getProductosCriticos(
            @RequestParam(defaultValue = "15") Integer threshold) {
        List<Producto> productos = productoService.getProductosCriticos(threshold);
        return ResponseEntity.ok(productos);
    }
    
    @GetMapping("/ofertas")
    public ResponseEntity<List<Producto>> getProductosEnOferta(
            @RequestParam(defaultValue = "300") BigDecimal precioMax) {
        List<Producto> productos = productoService.getProductosEnOferta(precioMax);
        return ResponseEntity.ok(productos);
    }
    
    @PostMapping
    @PreAuthorize("hasRole('ADMINISTRADOR') or hasRole('VENDEDOR')")
    public ResponseEntity<Producto> createProducto(@Valid @RequestBody Producto producto) {
        Producto nuevoProducto = productoService.createProducto(producto);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevoProducto);
    }
    
    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMINISTRADOR') or hasRole('VENDEDOR')")
    public ResponseEntity<Producto> updateProducto(@PathVariable Long id, 
                                                     @Valid @RequestBody Producto producto) {
        Producto productoActualizado = productoService.updateProducto(id, producto);
        return ResponseEntity.ok(productoActualizado);
    }
    
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMINISTRADOR') or hasRole('VENDEDOR')")
    public ResponseEntity<Void> deleteProducto(@PathVariable Long id) {
        productoService.deleteProducto(id);
        return ResponseEntity.noContent().build();
    }
}


