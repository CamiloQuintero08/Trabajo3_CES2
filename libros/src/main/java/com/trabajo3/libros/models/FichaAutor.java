package com.trabajo3.libros.models;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

public class FichaAutor {

    private int id;

    @NotNull(message = "El ID del autor es obligatorio.")
    @Min(value = 1, message = "ID de autor inválido.")
    private Integer autorId;

    @NotEmpty(message = "El sitio web es obligatorio")
    private String sitioWeb;

    @NotEmpty(message = "La biografía es obligatoria")
    private String biografiaBreve;

    @NotEmpty(message = "La agencia literaria es obligatoria")
    private String agenciaLiteraria;

    // Referencia opcional al Autor
    private Autor autor;

    public FichaAutor() {}

    // Getters y Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public Integer getAutorId() { return autorId; }
    public void setAutorId(Integer autorId) { this.autorId = autorId; }

    public String getSitioWeb() { return sitioWeb; }
    public void setSitioWeb(String sitioWeb) { this.sitioWeb = sitioWeb; }

    public String getBiografiaBreve() { return biografiaBreve; }
    public void setBiografiaBreve(String biografiaBreve) { this.biografiaBreve = biografiaBreve; }

    public String getAgenciaLiteraria() { return agenciaLiteraria; }
    public void setAgenciaLiteraria(String agenciaLiteraria) { this.agenciaLiteraria = agenciaLiteraria; }

    public Autor getAutor() { return autor; }
    public void setAutor(Autor autor) { this.autor = autor; }
}
