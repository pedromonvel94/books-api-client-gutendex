package com.books_api_client_gutendex.models;

import com.fasterxml.jackson.annotation.JsonAlias;

import java.util.List;

public class Libro {

    int idLibro;
    String nombreLibro;
    List<String> autores;
    Integer conteoDescargas;

    public Libro(int idLibro, String nombreLibro, List<String> autores, Integer conteoDescargas) {
        this.idLibro = idLibro;
        this.nombreLibro = nombreLibro;
        this.autores = autores;
        this.conteoDescargas = conteoDescargas;
    }

    public int getIdLibro() {
        return idLibro;
    }

    public void setIdLibro(int idLibro) {
        this.idLibro = idLibro;
    }

    public String getNombreLibro() {
        return nombreLibro;
    }

    public void setNombreLibro(String nombreLibro) {
        this.nombreLibro = nombreLibro;
    }

    public List<String> getAutores() {
        return autores;
    }

    public void setAutores(List<String> autores) {
        this.autores = autores;
    }

    public Integer getConteoDescargas() {
        return conteoDescargas;
    }

    public void setConteoDescargas(Integer conteoDescargas) {
        this.conteoDescargas = conteoDescargas;
    }

    @Override
    public String toString() {
        return "Libro: " +
                "idLibro=" + idLibro +
                ", nombreLibro='" + nombreLibro + '\'' +
                ", autores=" + autores +
                ", conteoDescargas=" + conteoDescargas;
    }
}
