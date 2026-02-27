package com.oracle_one.challege_literatura.principal;

import com.oracle_one.challege_literatura.models.*;
import com.oracle_one.challege_literatura.repository.LibroRepository;
import com.oracle_one.challege_literatura.service.ConsumoAPI;
import com.oracle_one.challege_literatura.service.ConvierteDatos;

import java.util.*;

public class Principal {
    private Scanner teclado = new Scanner(System.in);
    private ConsumoAPI consumoAPI = new ConsumoAPI();
    private final String URL_BASE = "https://gutendex.com/books";
    private ConvierteDatos conversor = new ConvierteDatos();
    private List<DatosLibro> datosLibroList = new ArrayList<>();
    private List<DatosPersona> datosPersonaList = new ArrayList<>();
    private LibroRepository repositorio;

    private List<Libro> libros;
    Optional<Libro> libroBuscado;

    public Principal(LibroRepository repository){
        this.repositorio = repository;
    }


    public void muestraMenu (){
        var opcion = -1;
        while (opcion !=0){
            var menu = """
                    1 - Buscar libro por titulo
                    2 - Listar libros registrados
                    3 - Listar autores registrados
                    4 - listar autores vivos en un determinado año
                    5 - listar libros por idioma
                    
                    0 salir
                    """;

            System.out.println(menu);
            opcion = teclado.nextInt();

            teclado.nextLine();

            switch (opcion){
                case 1:
                    buscarLibroPorTitulo();
                    break;

                case 2:
                    buscarLibrosRegistrados();
                    break;
                case 3:
                    buscarAutoresRegistrados();
                    break;
                case 4:
                    buscarAutoresVivosPorAnio();
                    break;
                case 5:
                    buscarLibrosPorIdioma();
                    break;
                case 0:
                    System.out.println("Cerrando la aplicación...");
                    break;
                default:
                    System.out.println("Opción inválida");
            }
        }
    }
    private DatosLibro getDatosLibro(){
        System.out.println("Escribe el nombre del libro que buscas:");
        var nombreLibro = teclado.nextLine();
        String url = URL_BASE + "/?search=" + nombreLibro.replace(" ", "+");

        var json = consumoAPI.obtenerDatos(url);
        System.out.println("JSON recibido: " + json);

        return conversor.obtenerDatos(json, DatosLibro.class);
    }

    private void buscarLibroPorTitulo() {
        System.out.println("Escribe el nombre del libro que buscas:");
        var nombreLibro = teclado.nextLine();

        String url = URL_BASE + "/?search=" + nombreLibro.replace(" ", "+");
        var json = consumoAPI.obtenerDatos(url);

        var datosBusqueda = conversor.obtenerDatos(json, DatosRespuesta.class);

        if (datosBusqueda.resultadoLibros() != null && !datosBusqueda.resultadoLibros().isEmpty()) {
            DatosLibro primerLibro = datosBusqueda.resultadoLibros().get(0);

            if (repositorio.findByTituloContainsIgnoreCase(primerLibro.titulo()).isPresent()) {
                System.out.println("El libro ya se encuentra registrado.");
            } else {
                Libro libro = new Libro(primerLibro);
                repositorio.save(libro);
                System.out.println(libro);
            }
        } else {
            System.out.println("Libro no encontrado.");
        }
    }

    // Método 2
    private void buscarLibrosRegistrados() {
        libros = repositorio.findAll();
        libros.forEach(System.out::println);
    }

    // Método 3
    private void buscarAutoresRegistrados() {
        List<Persona> autores = repositorio.buscarTodosLosAutores();
        autores.forEach(a -> System.out.println(
                "Autor: " + a.getNombre() + " | Nacimiento: " + a.getAnioNacimiento() + " | Muerte: " + a.getAnioMuerte()
        ));
    }

    // Método 4
    private void buscarAutoresVivosPorAnio() {
        System.out.println("Ingresa el año que deseas consultar:");
        try {
            var anio = teclado.nextInt();
            teclado.nextLine();
            List<Persona> autoresVivos = repositorio.buscarAutoresVivosEnAnio(anio);
            if (autoresVivos.isEmpty()) {
                System.out.println("No se encontraron autores vivos en ese año.");
            } else {
                autoresVivos.forEach(a -> System.out.println("Autor vivo: " + a.getNombre()));
            }
        } catch (InputMismatchException e) {
            System.out.println("Error: Ingresa un año válido en número.");
            teclado.nextLine();
        }
    }

    // Método 5
    private void buscarLibrosPorIdioma() {
        System.out.println("""
            Ingrese el idioma para buscar los libros:
            es - español
            en - inglés
            fr - francés
            pt - portugués
            """);
        var idiomaInput = teclado.nextLine();
        List<Libro> librosPorIdioma = repositorio.findByIdiomas(idiomaInput);

        if (librosPorIdioma.isEmpty()) {
            System.out.println("No hay libros registrados en ese idioma.");
        } else {
            librosPorIdioma.forEach(System.out::println);
        }
    }
 }
