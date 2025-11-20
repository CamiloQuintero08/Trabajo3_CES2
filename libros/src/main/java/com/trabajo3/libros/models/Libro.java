package com.trabajo3.libros.models;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

public class Libro {
    private int id;

    @NotEmpty(message = "El título es obligatorio")
    private String titulo;

    @NotEmpty(message = "El género es obligatorio")
    private String genero;

    @NotNull(message = "Debe seleccionar un autor")
    private Integer autorId; 

    public Libro() {}

    public Libro(int id, String titulo, String genero, Integer autorId) {
        this.id = id;
        this.titulo = titulo;
        this.genero = genero;
        this.autorId = autorId;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public String getGenero() { return genero; }
    public void setGenero(String genero) { this.genero = genero; }

    public Integer getAutorId() { return autorId; }
    public void setAutorId(Integer autorId) { this.autorId = autorId; }
}


