package com.aluracursos.literalura;

import com.aluracursos.literalura.servicio.LibroService;
import com.aluracursos.literalura.servicio.AutorService;
import com.aluracursos.literalura.util.Consola;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import io.github.cdimascio.dotenv.Dotenv;

@SpringBootApplication
public class LiteraluraApplication implements CommandLineRunner {

	private final LibroService libroService;
	private final AutorService autorService;

	public LiteraluraApplication(LibroService libroService, AutorService autorService) {
		this.libroService = libroService;
		this.autorService = autorService;
	}

	public static void main(String[] args) {
		Dotenv dotenv = Dotenv.configure()
				.directory(System.getProperty("user.dir")) // carpeta raíz del proyecto
				.ignoreIfMalformed()
				.ignoreIfMissing()
				.load();

		// Asignar a las propiedades de Spring
		System.setProperty("spring.datasource.url",
				"jdbc:postgresql://localhost:5432/literalura");
		System.setProperty("spring.datasource.username", dotenv.get("DB_USER", "postgres"));
		System.setProperty("spring.datasource.password", dotenv.get("DB_PASSWORD", "admin"));

		SpringApplication.run(LiteraluraApplication.class, args);
	}

	@Override
	public void run(String... args) {
		int opcion;
		System.out.println("\n================================================================");
		System.out.println("Bienvenido(a) a LiterAlura: Aplicación de gestión de libros.");
		System.out.println("================================================================");

		do {
			System.out.println("\n================= MENÚ PRINCIPAL =================");
			System.out.println("1. Buscar libro por título.");
			System.out.println("2. Listar libros registrados.");
			System.out.println("3. Listar autores registrados.");
			System.out.println("4. Listar autores vivos en un determinado año.");
			System.out.println("5. Listar libros por idioma.");
			System.out.println("6. Salir.");
			System.out.println("==================================================");
			opcion = Consola.leerEntero("Por favor, ingrese una opción: ");
			System.out.println("==================================================");

			switch (opcion) {
				case 1 -> libroService.buscarLibroPorTitulo();
				case 2 -> libroService.listarLibros();
				case 3 -> autorService.listarAutores();
				case 4 -> autorService.listarAutoresVivos();
				case 5 -> libroService.listarLibrosPorIdioma();
				case 6 -> System.out.println("Saliendo de la aplicación...\n" +
						"Esperamos que haya disfrutado de la experiencia.\n" +
						"¡Hasta pronto!\n" +
						"==================================================");
				default -> System.out.println("Opción inválida.\n");
			}
		} while (opcion != 6);
	}
}