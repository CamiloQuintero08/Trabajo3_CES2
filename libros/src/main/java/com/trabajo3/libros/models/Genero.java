package com.trabajo3.libros.models;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.util.List;
import java.util.ArrayList;

@Entity
@Table(name = "genero")
public class Genero {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @NotBlank(message = "El nombre es obligatorio")
    @Column(name = "nombre_genero")
    private String nombre;

    @NotBlank(message = "La descripción es obligatoria")
    private String descripcion;

    @NotBlank(message = "El público objetivo es obligatorio")
    @Column(name = "publico_objetivo")
    private String publicoObjetivo;

    @Min(value = 1, message = "Popularidad mínima es 1")
    @Max(value = 10, message = "Popularidad máxima es 10")
    @Column(name = "popularidad_nivel")
    private int popularidadNivel;

    // Campo para la relación N:M con Autor
    @Transient
    private boolean asignado;

    @ManyToMany(mappedBy = "generos")
    private List<Libro> libros = new ArrayList<>();

    public Genero() {
    }

    public Genero(int id, String nombre, String descripcion, String publicoObjetivo, int popularidadNivel) {
        this.id = id;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.publicoObjetivo = publicoObjetivo;
        this.popularidadNivel = popularidadNivel;
    }

    // --- Getters y Setters ---
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getPublicoObjetivo() {
        return publicoObjetivo;
    }

    public void setPublicoObjetivo(String publicoObjetivo) {
        this.publicoObjetivo = publicoObjetivo;
    }

    public int getPopularidadNivel() {
        return popularidadNivel;
    }

    public void setPopularidadNivel(int popularidadNivel) {
        this.popularidadNivel = popularidadNivel;
    }

    public boolean isAsignado() {
        return asignado;
    }

    public void setAsignado(boolean asignado) {
        this.asignado = asignado;
    }
}
