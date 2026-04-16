package com.editorial.api.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "revista")

public class Revista {
    
    @Id
    private String issn;

    private String nombre;
    private String tematica;

    @Column(name = "numero_edicion")
    private Short numeroEdicion;

    @Column(name = "anio_publicacion")
    private Integer anioPublicacion;

    private String idioma;
    private String periodicidad;
    private String url;

    //Relacion 1:N con articulo
    @OneToMany(mappedBy = "revista", cascade = CascadeType.ALL)
    @JsonIgnore //Evita bucle infinito al serializar a JSON
    private List<Articulo> articulos;

    public String getIssn() {
        return issn;
    }

    public void setIssn(String issn) {
        this.issn = issn;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getTematica() {
        return tematica;
    }

    public void setTematica(String tematica) {
        this.tematica = tematica;
    }

    public Short getNumeroEdicion() {
        return numeroEdicion;
    }

    public void setNumeroEdicion(Short numeroEdicion) {
        this.numeroEdicion = numeroEdicion;
    }

    public Integer getAnioPublicacion() {
        return anioPublicacion;
    }

    public void setAnioPublicacion(Integer anioPublicacion) {
        this.anioPublicacion = anioPublicacion;
    }

    public String getIdioma() {
        return idioma;
    }

    public void setIdioma(String idioma) {
        this.idioma = idioma;
    }

    public String getPeriodicidad() {
        return periodicidad;
    }

    public void setPeriodicidad(String periodicidad) {
        this.periodicidad = periodicidad;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public List<Articulo> getArticulos() {
        return articulos;
    }

    public void setArticulos(List<Articulo> articulos) {
        this.articulos = articulos;
    }

    //Gettes y Setteres
    


}
