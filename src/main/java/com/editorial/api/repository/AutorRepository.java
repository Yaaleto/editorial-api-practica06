package com.editorial.api.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.editorial.api.model.Autor;


@Repository
public interface AutorRepository extends JpaRepository<Autor, Integer> {
    //Consejo de Query Methods
    //Hereda findAll() para:GET
    //Hereda save() para: PUT api/autores

}
