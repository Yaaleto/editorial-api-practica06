package com.editorial.api.controller;

import java.util.List;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;

import com.editorial.api.model.Articulo;
import com.editorial.api.model.Revista;
import com.editorial.api.repository.ArticuloRepository;
import com.editorial.api.repository.RevistaRepository;


@RestController
@RequestMapping("/api/revistas")    
public class RevistaController {
    
    //Ambos repos para usar
    @Autowired
    private RevistaRepository revistaRepository;

    @Autowired
    private ArticuloRepository articuloRepository;


    // GET /api/revistas -> Listar todas las revistas
    @GetMapping
    public List<Revista> listarTodas() {
        return revistaRepository.findAll();
    }

    // GET /api/revistas/{issn}/articulos -> Listar artículos de una revista con paginación
    @GetMapping("/{issn}/articulos")
    public Page<Articulo> listarArticulosPorRevista(
            @PathVariable String issn,
            @RequestParam(defaultValue = "0") int page, // Número de página
            @RequestParam(defaultValue = "5") int size  // Registros por página
    ) {
        // Configuración de la paginación
        Pageable pageable = PageRequest.of(page, size);
        
        // Buscar artículos por ISSN de la revista con paginación
        return articuloRepository.findByRevistaIssn(issn, pageable);
    }
    
}
