package com.books_api_client_gutendex.models;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public record DatosLibros(
        @JsonAlias("id") int idLibro,
        @JsonAlias("title") String nombreLibro,
        @JsonAlias("authors") List<DatosAutor> autores,
        @JsonAlias("download_count") Integer conteoDescargas
        /*
        @JsonAlias("count") int idLibro,
        @JsonAlias("next") int next,
        @JsonAlias("previous") int previous
        */
        ) {

}
