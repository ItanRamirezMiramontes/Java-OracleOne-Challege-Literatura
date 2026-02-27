package com.oracle_one.challege_literatura.models;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "autores")
public class Persona {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    private String nombre;
    private int anioNacimiento;
    private int anioMuerte;

    @ManyToMany(mappedBy = "autores", fetch = FetchType.EAGER)
    private List<Libro> libros = new ArrayList<>();

    // Constructor vacío requerido por JPA
    public Persona() {}

    // Constructor para mapear desde el Record (DTO)
    public Persona(DatosPersona datosPersona) {
        this.nombre = datosPersona.nombre();
        this.anioNacimiento = datosPersona.anioNacimiento();
        this.anioMuerte = datosPersona.anioMuerte();
    }

    public Persona(Persona persona) {
    }

    // --- GETTERS Y SETTERS ---
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public int getAnioNacimiento() { return anioNacimiento; }
    public void setAnioNacimiento(int anioNacimiento) { this.anioNacimiento = anioNacimiento; }

    public int getAnioMuerte() { return anioMuerte; }
    public void setAnioMuerte(int anioMuerte) { this.anioMuerte = anioMuerte; }

    public List<Libro> getLibros() { return libros; }
    public void setLibros(List<Libro> libros) { this.libros = libros; }

    @Override
    public String toString() {
        return "Autor: " + nombre + " (" + anioNacimiento + " - " + anioMuerte + ")";
    }
}