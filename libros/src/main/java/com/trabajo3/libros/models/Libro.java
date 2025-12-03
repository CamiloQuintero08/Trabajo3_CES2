package com.trabajo3.libros.models;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Min;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;
import java.util.List;
import java.util.ArrayList;

@Entity
@Table(name = "libro")
public class Libro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @NotEmpty(message = "El título es obligatorio.")
    private String titulo;

    @NotNull(message = "Debe seleccionar un autor.")
    @Column(name = "autor_id", insertable = false, updatable = false)
    private Integer autorId;

    @ManyToOne
    @JoinColumn(name = "autor_id")
    private Autor autor;

    @NotEmpty(message = "El ISBN es obligatorio.")
    private String isbn;

    @Min(value = 1, message = "El número de páginas debe ser mayor a 0.")
    @Column(name = "numero_paginas")
    private int numeroPaginas;

    @NotNull(message = "La fecha de publicación es obligatoria.")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @Column(name = "fecha_publicacion")
    private LocalDate fechaPublicacion;

    // Campos para manejar múltiples géneros
    @Transient
    private List<Integer> generosIds; // IDs de géneros seleccionados (para formulario)

    @Transient
    private List<String> generosNombres; // Nombres de géneros (para visualización)

    @ManyToMany
    @JoinTable(name = "libro_genero", joinColumns = @JoinColumn(name = "libro_id"), inverseJoinColumns = @JoinColumn(name = "genero_id"))
    private List<Genero> generos = new ArrayList<>();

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

    public Autor getAutor() {
        return autor;
    }

    public void setAutor(Autor autor) {
        this.autor = autor;
    }

    public List<Genero> getGeneros() {
        return generos;
    }

    public void setGeneros(List<Genero> generos) {
        this.generos = generos;
    }

    // Método helper para obtener géneros como string separado por comas
    public String getGenerosString() {
        if (generos != null && !generos.isEmpty()) {
            return generos.stream().map(Genero::getNombre).collect(java.util.stream.Collectors.joining(", "));
        }
        if (generosNombres != null && !generosNombres.isEmpty()) {
            return String.join(", ", generosNombres);
        }
        return "Sin género";
    }
}
