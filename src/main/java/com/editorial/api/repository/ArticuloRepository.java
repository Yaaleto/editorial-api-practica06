package com.editorial.api.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.editorial.api.model.Articulo;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

@Repository
public interface ArticuloRepository extends JpaRepository<Articulo, String> {
    // 1. Listar artículos de una revista específica con paginación 
    // Spring entiende que "RevistaIssn" navega a la entidad Revista y busca por su ID
    Page<Articulo> findByRevistaIssn(String issn, Pageable pageable);

    // 2. Buscar artículos por título usando LIKE 
    // "Containing" equivale al LIKE %titulo% de SQL
    List<Articulo> findByTituloContaining(String titulo);

    // 3. Listar artículos en los que participa un autor 
    // Navega: Articulo -> Lista de AutorArticulo (autores) -> Autor -> codigo
    List<Articulo> findByAutoresAutorCodigo(Integer codigo);

    
}
