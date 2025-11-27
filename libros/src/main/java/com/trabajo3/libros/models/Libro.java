package com.trabajo3.libros.models;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Min;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;
import java.util.List;

public class Libro {

    private int id;

    @NotEmpty(message = "El título es obligatorio.")
    private String titulo;

    @NotNull(message = "Debe seleccionar un autor.")
    private Integer autorId;

    @NotEmpty(message = "El ISBN es obligatorio.")
    private String isbn;

    @Min(value = 1, message = "El número de páginas debe ser mayor a 0.")
    private int numeroPaginas;

    @NotNull(message = "La fecha de publicación es obligatoria.")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate fechaPublicacion;

    // Campos para manejar múltiples géneros
    private List<Integer> generosIds; // IDs de géneros seleccionados (para formulario)
    private List<String> generosNombres; // Nombres de géneros (para visualización)

    public Libro() {
    }

    public Libro(int id, String titulo, Integer autorId, String isbn, int numeroPaginas, LocalDate fechaPublicacion) {
        this.id = id;
        this.titulo = titulo;
        this.autorId = autorId;
        this.isbn = isbn;
        this.numeroPaginas = numeroPaginas;
        this.fechaPublicacion = fechaPublicacion;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public Integer getAutorId() {
        return autorId;
    }

    public void setAutorId(Integer autorId) {
        this.autorId = autorId;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public int getNumeroPaginas() {
        return numeroPaginas;
    }

    public void setNumeroPaginas(int numeroPaginas) {
        this.numeroPaginas = numeroPaginas;
    }

    public LocalDate getFechaPublicacion() {
        return fechaPublicacion;
    }

    public void setFechaPublicacion(LocalDate fechaPublicacion) {
        this.fechaPublicacion = fechaPublicacion;
    }

    public List<Integer> getGenerosIds() {
        return generosIds;
    }

    public void setGenerosIds(List<Integer> generosIds) {
        this.generosIds = generosIds;
    }

    public List<String> getGenerosNombres() {
        return generosNombres;
    }

    public void setGenerosNombres(List<String> generosNombres) {
        this.generosNombres = generosNombres;
    }

    // Método helper para obtener géneros como string separado por comas
    public String getGenerosString() {
        if (generosNombres == null || generosNombres.isEmpty()) {
            return "Sin género";
        }
        return String.join(", ", generosNombres);
    }
}
