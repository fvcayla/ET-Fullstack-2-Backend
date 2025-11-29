package com.techstore.controller.v1;

import com.techstore.dto.BoletaRequest;
import com.techstore.model.Boleta;
import com.techstore.service.BoletaService;
import com.techstore.security.UserPrincipal;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/v1/boletas")
@CrossOrigin(origins = "*")
public class BoletaController {
    
    @Autowired
    private BoletaService boletaService;
    
    @GetMapping
    @PreAuthorize("hasRole('ADMINISTRADOR') or hasRole('VENDEDOR')")
    public ResponseEntity<List<Boleta>> getAllBoletas() {
        List<Boleta> boletas = boletaService.getAllBoletas();
        return ResponseEntity.ok(boletas);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Boleta> getBoletaById(@PathVariable Long id,
                                                 @AuthenticationPrincipal UserPrincipal userPrincipal) {
        Optional<Boleta> boleta = boletaService.getBoletaById(id);
        
        if (boleta.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        
        // Cliente solo puede ver sus propias boletas
        if (userPrincipal.getRol().equals("CLIENTE") && 
            !boleta.get().getUsuario().getIdUsuario().equals(userPrincipal.getId())) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
        }
        
        return ResponseEntity.ok(boleta.get());
    }
    
    @GetMapping("/usuario/{idUsuario}")
    @PreAuthorize("hasRole('ADMINISTRADOR') or hasRole('VENDEDOR') or (hasRole('CLIENTE') and #idUsuario == authentication.principal.id)")
    public ResponseEntity<List<Boleta>> getBoletasByUsuario(@PathVariable Long idUsuario) {
        List<Boleta> boletas = boletaService.getBoletasByUsuario(idUsuario);
        return ResponseEntity.ok(boletas);
    }
    
    @PostMapping
    public ResponseEntity<Boleta> createBoleta(@Valid @RequestBody BoletaRequest boletaRequest,
                                                @AuthenticationPrincipal UserPrincipal userPrincipal) {
        Boleta boleta = boletaService.createBoleta(userPrincipal.getId(), boletaRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(boleta);
    }
    
    @PutMapping("/{id}/estado")
    @PreAuthorize("hasRole('ADMINISTRADOR') or hasRole('VENDEDOR')")
    public ResponseEntity<Boleta> updateEstadoBoleta(@PathVariable Long id,
                                                     @RequestParam Boleta.EstadoBoleta estado) {
        Boleta boleta = boletaService.updateEstadoBoleta(id, estado);
        return ResponseEntity.ok(boleta);
    }
    
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMINISTRADOR')")
    public ResponseEntity<Void> deleteBoleta(@PathVariable Long id) {
        boletaService.deleteBoleta(id);
        return ResponseEntity.noContent().build();
    }
}


