package com.oracle_one.challege_literatura.models;

import jakarta.persistence.*;
import java.util.List;
import java.util.stream.Collectors;

@Entity
@Table(name = "libros")
public class Libro {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    private String titulo;

    @ManyToMany(fetch = FetchType.EAGER, cascade = CascadeType.ALL)
    @JoinTable(
            name = "libro_autores",
            joinColumns = @JoinColumn(name = "libro_id"),
            inverseJoinColumns = @JoinColumn(name = "autor_id")
    )
    private List<Persona> autores;

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "libro_idiomas", joinColumns = @JoinColumn(name = "libro_id"))
    @Column(name = "idioma")
    private List<String> idiomas;

    private Double numeroDescargas;

    // Constructor vacío
    public Libro() {}

    // Constructor que procesa el Record de la API
    public Libro(DatosLibro datos) {
        this.titulo = datos.titulo();
        this.idiomas = datos.idiomas();
        // Conversión de Records DatosPersona a Entidades Persona
        this.autores = datos.autores().stream()
                .map(Persona::new)
                .collect(Collectors.toList());
    }

    // --- GETTERS Y SETTERS ---
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public List<Persona> getAutores() { return autores; }
    public void setAutores(List<Persona> autores) { this.autores = autores; }

    public List<String> getIdiomas() { return idiomas; }
    public void setIdiomas(List<String> idiomas) { this.idiomas = idiomas; }

    public Double getNumeroDescargas() { return numeroDescargas; }
    public void setNumeroDescargas(Double numeroDescargas) { this.numeroDescargas = numeroDescargas; }

    @Override
    public String toString() {
        return "---------- LIBRO ----------\n" +
                "Título: " + titulo + "\n" +
                "Autores: " + autores.stream().map(Persona::getNombre).collect(Collectors.joining(", ")) + "\n" +
                "Idiomas: " + String.join(", ", idiomas) + "\n" +
                "Descargas: " + numeroDescargas + "\n" +
                "---------------------------";
    }
}