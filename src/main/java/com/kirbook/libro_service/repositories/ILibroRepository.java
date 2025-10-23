package com.kirbook.libro_service.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.kirbook.libro_service.models.Libro;

@Repository
public interface ILibroRepository extends JpaRepository<Libro, Integer> {

    @Query("SELECT l FROM Libro l " +
            "WHERE LOWER(l.titulo) LIKE LOWER(CONCAT('%', :frase, '%')) " +
            "OR LOWER(l.autor.nombre) LIKE LOWER(CONCAT('%', :frase, '%'))")
    List<Libro> buscarPorTituloOAutor(@Param("frase") String frase);

    List<Libro> findByCategoria_Id(int idCategoria);

}
