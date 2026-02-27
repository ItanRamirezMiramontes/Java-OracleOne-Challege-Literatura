package com.oracle_one.challege_literatura.repository;

import com.oracle_one.challege_literatura.models.Libro;
import com.oracle_one.challege_literatura.models.Persona;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface LibroRepository extends JpaRepository<Libro, Long> {
    Optional<Libro> findByTituloContainsIgnoreCase(String titulo);

    // Método 5: Filtrar por idioma
    List<Libro> findByIdiomas(String idioma);

    // Método 3 y 4: Consulta de autores (Usamos JPQL para acceder a la tabla autores)
    @Query("SELECT DISTINCT a FROM Libro l JOIN l.autores a")
    List<Persona> buscarTodosLosAutores();

    @Query("SELECT DISTINCT a FROM Libro l JOIN l.autores a WHERE a.anioNacimiento <= :anio AND (a.anioMuerte IS NULL OR a.anioMuerte >= :anio)")
    List<Persona> buscarAutoresVivosEnAnio(int anio);
}