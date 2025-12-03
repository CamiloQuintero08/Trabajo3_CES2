package com.trabajo3.libros.models;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;

@Entity
@Table(name = "ficha_autor")
public class FichaAutor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name = "autor_id", insertable = false, updatable = false)
    private Integer autorId;

    @OneToOne
    @JoinColumn(name = "autor_id")
    private Autor autor;

    @NotEmpty(message = "El sitio web es obligatorio")
    @Column(name = "sitio_web")
    private String sitioWeb;

    @NotEmpty(message = "La biografía es obligatoria")
    @Column(name = "biografia_breve")
    private String biografiaBreve;

    @NotEmpty(message = "La agencia literaria es obligatoria")
    @Column(name = "agencia_literaria")
    private String agenciaLiteraria;

    public FichaAutor() {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Integer getAutorId() {
        return autorId;
    }

    public void setAutorId(Integer autorId) {
        this.autorId = autorId;
    }

    public Autor getAutor() {
        return autor;
    }

    public void setAutor(Autor autor) {
        this.autor = autor;
    }

    public String getSitioWeb() {
        return sitioWeb;
    }

    public void setSitioWeb(String sitioWeb) {
        this.sitioWeb = sitioWeb;
    }

    public String getBiografiaBreve() {
        return biografiaBreve;
    }

    public void setBiografiaBreve(String biografiaBreve) {
        this.biografiaBreve = biografiaBreve;
    }

    public String getAgenciaLiteraria() {
        return agenciaLiteraria;
    }

    public void setAgenciaLiteraria(String agenciaLiteraria) {
        this.agenciaLiteraria = agenciaLiteraria;
    }
}
