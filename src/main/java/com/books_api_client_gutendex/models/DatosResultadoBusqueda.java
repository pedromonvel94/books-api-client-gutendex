package com.books_api_client_gutendex.models;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public record DatosResultadoBusqueda(
        @JsonAlias("count") int numeroResultado,
        @JsonAlias("results") List<DatosLibros> resultados
    ) {
}
