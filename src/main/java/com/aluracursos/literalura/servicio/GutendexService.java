package com.aluracursos.literalura.servicio;

import com.aluracursos.literalura.modelo.Autor;
import com.aluracursos.literalura.modelo.Libro;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Optional;

@Service
public class GutendexService {

    private static final String BASE_URL = "https://gutendex.com/books/?search=";
    private final ObjectMapper mapper = new ObjectMapper();

    public Optional<Libro> buscarLibroPorTitulo(String titulo) {
        try (HttpClient client = HttpClient.newHttpClient()) {
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(BASE_URL + titulo.replace(" ", "%20")))
                    .build();

            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            JsonNode root = mapper.readTree(response.body());
            JsonNode resultados = root.get("results");

            if (resultados.isArray() && !resultados.isEmpty()) {
                for (JsonNode libroJson : resultados) {
                    String tituloEncontrado = libroJson.get("title").asText();

                    // Verificar si el título encontrado contiene el título buscado
                    if (tituloEncontrado.toLowerCase().contains(titulo.toLowerCase())) {
                        Libro libro = new Libro();
                        libro.setTitulo(tituloEncontrado);
                        libro.setIdioma(libroJson.get("languages").get(0).asText());
                        libro.setDescargas(libroJson.get("download_count").asInt());

                        JsonNode autorJson = libroJson.get("authors").get(0);
                        Autor autor = new Autor();
                        autor.setNombre(autorJson.get("name").asText());
                        autor.setAnioNacimiento(
                                autorJson.get("birth_year").isNull() ? null : autorJson.get("birth_year").asInt()
                        );
                        autor.setAnioFallecimiento(
                                autorJson.get("death_year").isNull() ? null : autorJson.get("death_year").asInt()
                        );

                        libro.setAutor(autor);
                        return Optional.of(libro);
                    }
                }
            }
        } catch (IOException | InterruptedException e) {
            System.out.println("\nOcurrió un error al conectarse con la API Gutendex." +
                    "\nInténtelo de nuevo más tarde.");
            //e.printStackTrace();
        }
        return Optional.empty();
    }
}