package com.aluracursos.literalura.servicio;

import com.aluracursos.literalura.modelo.Autor;
import com.aluracursos.literalura.modelo.Libro;
import com.aluracursos.literalura.repositorio.AutorRepository;
import com.aluracursos.literalura.repositorio.LibroRepository;
import com.aluracursos.literalura.util.Consola;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class LibroService {

    private final LibroRepository libroRepo;
    private final AutorRepository autorRepo;
    private final GutendexService gutendex;

    public LibroService(LibroRepository libroRepo, AutorRepository autorRepo, GutendexService gutendex) {
        this.libroRepo = libroRepo;
        this.autorRepo = autorRepo;
        this.gutendex = gutendex;
    }

    public void buscarLibroPorTitulo() {
        String titulo = Consola.leerTexto("Ingrese el título del libro: ");
        Optional<Libro> optLibro = gutendex.buscarLibroPorTitulo(titulo);
        System.out.println("================================================");

        if (optLibro.isEmpty()) {
            System.out.println("\n-----------------------------------------------------" +
                    "\nNo se encontró ningún libro con el título buscado." +
                    "\n-----------------------------------------------------");
            return;
        }

        Libro libro = optLibro.get();

        if (libroRepo.findByTituloIgnoreCase(libro.getTitulo()).isPresent()) {
            System.out.println("\n---------------------- LIBRO ----------------------");
            System.out.println("Título: " + libro.getTitulo());
            System.out.println("--------------------------------------------------" +
                    "\n¡ Libro existente en la base de datos !" + "\nNo puede agregarse el mismo libro más de una vez." +
                    "\n--------------------------------------------------");
            return;
        }

        Autor autor = libro.getAutor();
        Optional<Autor> autorExistente = autorRepo.findByNombreContainingIgnoreCase(autor.getNombre()).stream().findFirst();

        if (autorExistente.isPresent()) {
            libro.setAutor(autorExistente.get());
        } else {
            autorRepo.save(autor);
        }

        libroRepo.save(libro);
        System.out.println("\n--------------------------------------------------" +
                "\n¡ Libro encontrado y agregado a la base de datos !\n" +
                "--------------------------------------------------");
        System.out.println("\n---------------------- LIBRO ----------------------");
        System.out.println("Título: " + libro.getTitulo());
        System.out.println("Autor: " + libro.getAutor().getNombre());
        System.out.println("Idioma: " + libro.getIdioma());
        System.out.println("Descargas: " + libro.getDescargas());
        System.out.println("--------------------------------------------------");
    }

    public void listarLibros() {
        libroRepo.findAll().forEach(l ->
                System.out.println("\n---------------------- LIBRO ----------------------" +
                        "\nTítulo: " + l.getTitulo() + " ." +
                        "\nAutor: " + l.getAutor().getNombre() + " ." +
                        "\nIdioma: " + l.getIdioma() + " ." +
                        "\nDescargas: " + l.getDescargas() + ".\n" +
                        "--------------------------------------------------")
        );
    }

    public void listarLibrosPorIdioma() {
        String idioma = Consola.leerTexto("Ingrese las siglas del idioma de su preferencia:" +
                "\nES - Español;" + "\nEN - Inglés;" + "\nFR - Francés;" + "\nPT - Portugués;" +
                "\n================================================\n").trim().toUpperCase();
        System.out.println("================================================");


        if (idioma.isEmpty()) {
            System.out.println("No ingresó ningún idioma. Intente nuevamente." +
                    "\n================================================");
            return;
        }

        String nombreIdioma;
        switch (idioma) {
            case "ES" -> nombreIdioma = "Español";
            case "EN" -> nombreIdioma = "Inglés";
            case "FR" -> nombreIdioma = "Francés";
            case "PT" -> nombreIdioma = "Portugués";
            default -> {
                System.out.println("Idioma no válido.\nSolo se permite: ES, EN, FR, PT." +
                        "\n================================================");
                return;
            }
        }

        List<Libro> libros = libroRepo.findByIdiomaIgnoreCase(idioma);

        if (libros.isEmpty()) {
            System.out.println("\n--------------------------------------------------------" +
                    "\nNo se encontraron libros en el idioma " + nombreIdioma + " (" + idioma + ")." +
                    "\n--------------------------------------------------------");
        } else {
            libros.forEach(l -> System.out.println("\n---------------------- LIBRO ----------------------" +
                    "\nTítulo: " + l.getTitulo() + " ." +
                    "\nAutor: " + l.getAutor().getNombre() + " ." +
                    "\nIdioma: " + l.getIdioma() + " ." +
                    "\nDescargas: " + l.getDescargas() + ".\n" +
                    "--------------------------------------------------")
            );
        }
    }
}
