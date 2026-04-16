package com.editorial.api.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.editorial.api.model.Articulo;
import com.editorial.api.model.Autor;
import com.editorial.api.repository.ArticuloRepository;
import com.editorial.api.repository.AutorRepository;

@RestController
@RequestMapping("/api/autores")
public class AutorController {

    @Autowired
    private AutorRepository autorRepository;
    @Autowired 
    private ArticuloRepository articuloRepository;


    // GET /api/autores -> Listar todos los autores
    @GetMapping
    public List<Autor> listarAutores(){
        return autorRepository.findAll();
    }

    // GET /api/autores/{id}/articulos -> Listar artículos de un autor específico
    @GetMapping("/{id}/articulos")
    public List<Articulo> listaArticulosPorAutor(@PathVariable Integer id){
        //Se usa el metodo del repositorio de articulos que filtra por el ID del autor
        return articuloRepository.findByAutoresAutorCodigo(id);
    }

    // PUT /api/autores -> Actualizar datos de un autor existente
    @PutMapping
    public Autor actualizarAutor(@RequestBody Autor autorActualizado) {
        if(autorActualizado.getCodigo() != null) {
            Autor autorExistente = autorRepository.findById(autorActualizado.getCodigo()).orElse(null);
            
            if (autorExistente != null) {
                    // Actualizamos todos los campos requeridos por la lógica del negocio
                    autorExistente.setNombre(autorActualizado.getNombre());
                    autorExistente.setCorreoElectronico(autorActualizado.getCorreoElectronico());
                    autorExistente.setAfiliacion(autorActualizado.getAfiliacion());
                    autorExistente.setPaisOrigen(autorActualizado.getPaisOrigen());
                    autorExistente.setResumenBiografico(autorActualizado.getResumenBiografico());
                    
                    return autorRepository.save(autorExistente);
                }
            
        }
        return null;
    }
}
