package com.oracle_one.challege_literatura.models;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.Column;
import jakarta.persistence.OneToMany;

import java.util.List;
@JsonIgnoreProperties(ignoreUnknown = true)
public record DatosPersona (
        @JsonAlias("name")
        String nombre,

        @JsonAlias("birth_year")
        int anioNacimiento,

        @JsonAlias("death_year")
        int anioMuerte){

}
