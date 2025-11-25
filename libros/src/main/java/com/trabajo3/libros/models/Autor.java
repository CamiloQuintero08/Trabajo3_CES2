package com.trabajo3.libros.models;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

public class Autor {

    private int id;

    @NotEmpty(message = "El nombre es obligatorio.")
    private String nombreCompleto;

    @NotEmpty(message = "El email es obligatorio.")
    @Email(message = "Formato de email inválido.")
    private String emailContacto;

    @NotNull(message = "Debe seleccionar una categoría.")
    private CategoriaAutor categoria;

    @NotNull(message = "La fecha de nacimiento es obligatoria.")
    private LocalDate fechaNacimiento;

    // Relación 1 a 1 con FichaAutor
    private FichaAutor fichaAutor;

    private List<Libro> libros = new ArrayList<>();

    public Autor() {}

    // Getters y Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNombreCompleto() { return nombreCompleto; }
    public void setNombreCompleto(String nombreCompleto) { this.nombreCompleto = nombreCompleto; }

    public String getEmailContacto() { return emailContacto; }
    public void setEmailContacto(String emailContacto) { this.emailContacto = emailContacto; }

    public CategoriaAutor getCategoria() { return categoria; }
    public void setCategoria(CategoriaAutor categoria) { this.categoria = categoria; }

    public LocalDate getFechaNacimiento() { return fechaNacimiento; }
    public void setFechaNacimiento(LocalDate fechaNacimiento) { this.fechaNacimiento = fechaNacimiento; }

    public FichaAutor getFichaAutor() { return fichaAutor; }
    public void setFichaAutor(FichaAutor fichaAutor) { this.fichaAutor = fichaAutor; }

    public List<Libro> getLibros() { return libros; }
    public void setLibros(List<Libro> libros) { this.libros = libros; }
}
