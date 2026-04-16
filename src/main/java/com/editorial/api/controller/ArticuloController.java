package com.editorial.api.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.editorial.api.model.Articulo;
import com.editorial.api.repository.ArticuloRepository;
import java.util.List;

@RestController
@RequestMapping("/api/articulos")
public class ArticuloController {
    @Autowired
    private ArticuloRepository articuloRepository;


    // POST /api/articulos -> Crear un nuevo artículo 
    @PostMapping
    public Articulo crearArticulo(@RequestBody Articulo articulo) {
    // 1. Vinculamos manualmente el artículo con cada autor en la lista
    articulo.prepararAutores();
    
    // 2. Ahora que ya no hay asociaciones null, guardamos
        return articuloRepository.save(articulo);
}

    // GET /api/articulos -> Buscar por título (con filtro LIKE) 
    @GetMapping
    public List<Articulo> buscarPorTitulo(@RequestParam(required = false) String titulo) {
        if (titulo != null && !titulo.isEmpty()) {
            return articuloRepository.findByTituloContaining(titulo);
        }
        return articuloRepository.findAll();
    }

    // GET /api/articulos/{doi} -> Obtener un artículo por su DOI
    @GetMapping("/{doi}")
    public Articulo obtenerArticulo(@PathVariable String doi) {
        return articuloRepository.findById(doi).orElse(null);
    }

    // PUT /api/articulos/{doi} -> Actualizar datos de un artículo 
    @PutMapping("/{doi}")
    public Articulo actualizarArticulo(@PathVariable String doi, @RequestBody Articulo actualizado) {
        return articuloRepository.findById(doi).map(articulo -> {
            articulo.setTitulo(actualizado.getTitulo());
            articulo.setResumen(actualizado.getResumen()); 
            articulo.setFechaRecepcion(actualizado.getFechaRecepcion());  
            articulo.setFechaPublicacion(actualizado.getFechaPublicacion());
            articulo.setPaginas(actualizado.getPaginas());
            articulo.setIdioma(actualizado.getIdioma());
            articulo.setEstado(actualizado.getEstado());
            articulo.setRevista(actualizado.getRevista());
            
            return articuloRepository.save(articulo);
        }).orElse(null);
    }


    // DELETE /api/articulos/{doi} -> Eliminar un artículo 
    @DeleteMapping("/{doi}")
    public void eliminarArticulo(@PathVariable String doi) {
        articuloRepository.deleteById(doi);
    }

    
}
