package com.trabajo3.libros.models;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Min;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

public class Libro {

    private int id;

    @NotEmpty(message = "El título es obligatorio.")
    private String titulo;

    @NotEmpty(message = "El género es obligatorio.")
    private String genero;

    @NotNull(message = "Debe seleccionar un autor.")
    private Integer autorId;

    @NotEmpty(message = "El ISBN es obligatorio.")
    private String isbn;

    @Min(value = 1, message = "El número de páginas debe ser mayor a 0.")
    private int numeroPaginas;

    @NotNull(message = "La fecha de publicación es obligatoria.")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate fechaPublicacion;

    public Libro() {}

    public Libro(int id, String titulo, String genero, Integer autorId, String isbn, int numeroPaginas, LocalDate fechaPublicacion) {
        this.id = id;
        this.titulo = titulo;
        this.genero = genero;
        this.autorId = autorId;
        this.isbn = isbn;
        this.numeroPaginas = numeroPaginas;
        this.fechaPublicacion = fechaPublicacion;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public String getGenero() { return genero; }
    public void setGenero(String genero) { this.genero = genero; }

    public Integer getAutorId() { return autorId; }
    public void setAutorId(Integer autorId) { this.autorId = autorId; }

    public String getIsbn() { return isbn; }
    public void setIsbn(String isbn) { this.isbn = isbn; }

    public int getNumeroPaginas() { return numeroPaginas; }
    public void setNumeroPaginas(int numeroPaginas) { this.numeroPaginas = numeroPaginas; }

    public LocalDate getFechaPublicacion() { return fechaPublicacion; }
    public void setFechaPublicacion(LocalDate fechaPublicacion) { this.fechaPublicacion = fechaPublicacion; }
}
