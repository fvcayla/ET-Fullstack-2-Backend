package com.techstore.service;

import com.techstore.model.Categoria;
import com.techstore.repository.CategoriaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class CategoriaService {
    
    @Autowired
    private CategoriaRepository categoriaRepository;
    
    public List<Categoria> getAllCategorias() {
        return categoriaRepository.findByActivoTrue();
    }
    
    public Optional<Categoria> getCategoriaById(Long id) {
        return categoriaRepository.findById(id)
                .filter(Categoria::getActivo);
    }
    
    public Categoria createCategoria(Categoria categoria) {
        if (categoriaRepository.existsByNombre(categoria.getNombre())) {
            throw new RuntimeException("La categoría ya existe");
        }
        categoria.setActivo(true);
        return categoriaRepository.save(categoria);
    }
    
    public Categoria updateCategoria(Long id, Categoria categoriaDetails) {
        Categoria categoria = categoriaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Categoría no encontrada"));
        
        if (!categoria.getNombre().equals(categoriaDetails.getNombre()) &&
            categoriaRepository.existsByNombre(categoriaDetails.getNombre())) {
            throw new RuntimeException("El nombre de categoría ya existe");
        }
        
        categoria.setNombre(categoriaDetails.getNombre());
        categoria.setDescripcion(categoriaDetails.getDescripcion());
        
        return categoriaRepository.save(categoria);
    }
    
    public void deleteCategoria(Long id) {
        Categoria categoria = categoriaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Categoría no encontrada"));
        
        if (!categoria.getProductos().isEmpty()) {
            throw new RuntimeException("No se puede eliminar la categoría porque tiene productos asociados");
        }
        
        categoria.setActivo(false);
        categoriaRepository.save(categoria);
    }
}


