package com.techstore.service;

import com.techstore.dto.BoletaRequest;
import com.techstore.model.Boleta;
import com.techstore.model.DetalleBoleta;
import com.techstore.model.Producto;
import com.techstore.model.Usuario;
import com.techstore.repository.BoletaRepository;
import com.techstore.repository.ProductoRepository;
import com.techstore.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class BoletaService {
    
    @Autowired
    private BoletaRepository boletaRepository;
    
    @Autowired
    private UsuarioRepository usuarioRepository;
    
    @Autowired
    private ProductoRepository productoRepository;
    
    public List<Boleta> getAllBoletas() {
        return boletaRepository.findAll();
    }
    
    public Optional<Boleta> getBoletaById(Long id) {
        return boletaRepository.findById(id);
    }
    
    public List<Boleta> getBoletasByUsuario(Long idUsuario) {
        return boletaRepository.findByUsuarioIdUsuario(idUsuario);
    }
    
    public Boleta createBoleta(Long idUsuario, BoletaRequest boletaRequest) {
        Usuario usuario = usuarioRepository.findById(idUsuario)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
        
        Boleta boleta = new Boleta();
        boleta.setUsuario(usuario);
        boleta.setEstado(Boleta.EstadoBoleta.PENDIENTE);
        boleta.setMetodoPago(boletaRequest.getMetodoPago());
        boleta.setDireccionEnvio(boletaRequest.getDireccionEnvio());
        
        List<DetalleBoleta> detalles = new ArrayList<>();
        BigDecimal total = BigDecimal.ZERO;
        
        for (BoletaRequest.ItemBoletaRequest item : boletaRequest.getItems()) {
            Producto producto = productoRepository.findById(item.getIdProducto())
                    .orElseThrow(() -> new RuntimeException("Producto no encontrado: " + item.getIdProducto()));
            
            if (producto.getStock() < item.getCantidad()) {
                throw new RuntimeException("Stock insuficiente para el producto: " + producto.getNombre());
            }
            
            DetalleBoleta detalle = new DetalleBoleta();
            detalle.setBoleta(boleta);
            detalle.setProducto(producto);
            detalle.setCantidad(item.getCantidad());
            detalle.setPrecioUnitario(producto.getPrecio());
            detalle.setSubtotal(producto.getPrecio().multiply(BigDecimal.valueOf(item.getCantidad())));
            
            detalles.add(detalle);
            total = total.add(detalle.getSubtotal());
            
            // Actualizar stock
            producto.setStock(producto.getStock() - item.getCantidad());
            productoRepository.save(producto);
        }
        
        boleta.setTotal(total);
        boleta.setDetalles(detalles);
        
        return boletaRepository.save(boleta);
    }
    
    public Boleta updateEstadoBoleta(Long id, Boleta.EstadoBoleta estado) {
        Boleta boleta = boletaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Boleta no encontrada"));
        boleta.setEstado(estado);
        return boletaRepository.save(boleta);
    }
    
    public void deleteBoleta(Long id) {
        Boleta boleta = boletaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Boleta no encontrada"));
        boletaRepository.delete(boleta);
    }
}


