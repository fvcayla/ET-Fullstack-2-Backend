package com.techstore.config;

import com.techstore.model.Categoria;
import com.techstore.model.Producto;
import com.techstore.model.Usuario;
import com.techstore.repository.CategoriaRepository;
import com.techstore.repository.ProductoRepository;
import com.techstore.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Component
public class DataInitializer implements CommandLineRunner {
    
    @Autowired
    private UsuarioRepository usuarioRepository;
    
    @Autowired
    private CategoriaRepository categoriaRepository;
    
    @Autowired
    private ProductoRepository productoRepository;
    
    @Autowired
    private PasswordEncoder passwordEncoder;
    
    @Override
    public void run(String... args) throws Exception {
        // Solo inicializar si no hay datos
        if (usuarioRepository.count() == 0) {
            initializeData();
        }
    }
    
    private void initializeData() {
        // Crear usuarios
        Usuario admin = new Usuario();
        admin.setNombre("Admin");
        admin.setEmail("admin@techstore.com");
        admin.setPassword(passwordEncoder.encode("admin123"));
        admin.setRol(Usuario.Rol.ADMINISTRADOR);
        admin.setActivo(true);
        admin.setFechaCreacion(LocalDateTime.now());
        usuarioRepository.save(admin);
        
        Usuario vendedor = new Usuario();
        vendedor.setNombre("Vendedor");
        vendedor.setEmail("vendedor@techstore.com");
        vendedor.setPassword(passwordEncoder.encode("vendedor123"));
        vendedor.setRol(Usuario.Rol.VENDEDOR);
        vendedor.setActivo(true);
        vendedor.setFechaCreacion(LocalDateTime.now());
        usuarioRepository.save(vendedor);
        
        Usuario cliente = new Usuario();
        cliente.setNombre("Juan Pérez");
        cliente.setEmail("juan@example.com");
        cliente.setPassword(passwordEncoder.encode("user123"));
        cliente.setRol(Usuario.Rol.CLIENTE);
        cliente.setActivo(true);
        cliente.setFechaCreacion(LocalDateTime.now());
        usuarioRepository.save(cliente);
        
        // Crear categorías
        Categoria categoria1 = new Categoria();
        categoria1.setNombre("Computadoras");
        categoria1.setDescripcion("Laptops y computadoras de escritorio");
        categoria1.setActivo(true);
        categoria1.setFechaCreacion(LocalDateTime.now());
        categoria1 = categoriaRepository.save(categoria1);
        
        Categoria categoria2 = new Categoria();
        categoria2.setNombre("Audio");
        categoria2.setDescripcion("Auriculares y sistemas de audio");
        categoria2.setActivo(true);
        categoria2.setFechaCreacion(LocalDateTime.now());
        categoria2 = categoriaRepository.save(categoria2);
        
        Categoria categoria3 = new Categoria();
        categoria3.setNombre("Móviles");
        categoria3.setDescripcion("Smartphones y accesorios");
        categoria3.setActivo(true);
        categoria3.setFechaCreacion(LocalDateTime.now());
        categoria3 = categoriaRepository.save(categoria3);
        
        // Crear productos
        Producto producto1 = new Producto();
        producto1.setNombre("Laptop Ultraligera");
        producto1.setDescripcion("Una laptop de alto rendimiento, ideal para trabajo y entretenimiento.");
        producto1.setPrecio(new BigDecimal("1200.00"));
        producto1.setStock(10);
        producto1.setImagen("https://via.placeholder.com/250x200/95a5a6/ffffff?text=Laptop");
        producto1.setCategoria(categoria1);
        producto1.setActivo(true);
        producto1.setFechaCreacion(LocalDateTime.now());
        productoRepository.save(producto1);
        
        Producto producto2 = new Producto();
        producto2.setNombre("Auriculares Inalámbricos");
        producto2.setDescripcion("Auriculares con cancelación de ruido y sonido de alta fidelidad.");
        producto2.setPrecio(new BigDecimal("150.00"));
        producto2.setStock(25);
        producto2.setImagen("https://via.placeholder.com/250x200/95a5a6/ffffff?text=Auriculares");
        producto2.setCategoria(categoria2);
        producto2.setActivo(true);
        producto2.setFechaCreacion(LocalDateTime.now());
        productoRepository.save(producto2);
        
        Producto producto3 = new Producto();
        producto3.setNombre("Smartphone 5G");
        producto3.setDescripcion("El smartphone más rápido con conectividad 5G.");
        producto3.setPrecio(new BigDecimal("800.00"));
        producto3.setStock(15);
        producto3.setImagen("https://via.placeholder.com/250x200/95a5a6/ffffff?text=Smartphone");
        producto3.setCategoria(categoria3);
        producto3.setActivo(true);
        producto3.setFechaCreacion(LocalDateTime.now());
        productoRepository.save(producto3);
    }
}


