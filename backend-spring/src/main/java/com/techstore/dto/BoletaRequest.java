package com.techstore.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.List;

@Data
public class BoletaRequest {
    @NotEmpty(message = "Los items son obligatorios")
    @Valid
    private List<ItemBoletaRequest> items;
    
    private String metodoPago;
    private String direccionEnvio;
    
    @Data
    public static class ItemBoletaRequest {
        @NotNull(message = "El ID del producto es obligatorio")
        private Long idProducto;
        
        @NotNull(message = "La cantidad es obligatoria")
        private Integer cantidad;
    }
}


