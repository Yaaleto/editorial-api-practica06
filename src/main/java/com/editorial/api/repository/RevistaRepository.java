package com.editorial.api.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.editorial.api.model.Revista;


@Repository
public interface RevistaRepository extends JpaRepository<Revista, String> {
    // Hereda findAll() para: GET /api/revistas
    
}
