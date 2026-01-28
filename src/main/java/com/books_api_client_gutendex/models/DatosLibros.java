package com.books_api_client_gutendex.models;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public record DatosLibros(
        @JsonAlias("id") int idLibro,
        @JsonAlias("title") String nombreLibro,
        @JsonAlias("authors") List<String> autores,
        @JsonAlias("download_count") int conteoDescargas
        ) {
}
