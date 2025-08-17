package com.aluracursos.literalura.servicio;

import com.aluracursos.literalura.modelo.Autor;
import com.aluracursos.literalura.repositorio.AutorRepository;
import com.aluracursos.literalura.util.Consola;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AutorService {

    private final AutorRepository autorRepo;

    public AutorService(AutorRepository autorRepo) {
        this.autorRepo = autorRepo;
    }

    public void listarAutores() {
        List<Autor> autores = autorRepo.findAll();

        if (autores.isEmpty()) {
            System.out.println("\n--------------------------------------------------" +
                    "\nNo se encontraron autores en la base de datos." +
                    "\n--------------------------------------------------");
            return;
        }

        autores.forEach(a -> {
            String nacimiento = (a.getAnioNacimiento() != null) ? String.valueOf(a.getAnioNacimiento()) : "No disponible";
            String fallecimiento = (a.getAnioFallecimiento() != null) ? String.valueOf(a.getAnioFallecimiento()) : "No disponible";

            System.out.println("\n---------------------- AUTOR ----------------------\n" +
                    a.getNombre() + "\n(n. " + nacimiento + " - f. " + fallecimiento + ")" +
                    "\n--------------------------------------------------");
        });
    }

    public void listarAutoresVivos() {
        int anio = Consola.leerEntero("Ingrese el año: ");
        System.out.println("================================================");
        List<Autor> autores = autorRepo.findByAnioNacimientoLessThanEqualAndAnioFallecimientoGreaterThanEqual(anio, anio);

        if (autores.isEmpty()) {
            System.out.println("\n--------------------------------------------------" +
                    "\nNo se encontraron autores vivos en el año " + anio + "." +
                    "\n--------------------------------------------------");
        } else {
            autores.forEach(a -> {
                String nacimiento = (a.getAnioNacimiento() != null) ? String.valueOf(a.getAnioNacimiento()) : "Desconocido";
                String fallecimiento = (a.getAnioFallecimiento() != null) ? String.valueOf(a.getAnioFallecimiento()) : "Desconocido";

                System.out.println("\n---------------------- AUTOR ----------------------\n" +
                        a.getNombre() + "\n(" + nacimiento + " - " + fallecimiento + ")" +
                        "\n--------------------------------------------------");
            });
        }
    }
}
