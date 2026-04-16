package com.editorial.api.model;

import jakarta.persistence.*;
import java.time.LocalDate;
//import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "articulo")
public class Articulo {

    @Id
    private String doi;

    private String titulo;
    private String resumen;

    @Column(name = "fecha_recepcion")
    private LocalDate fechaRecepcion;

    @Column(name = "fecha_publicacion")
    private LocalDate fechaPublicacion;

    private Short paginas;
    private String idioma;
    private String estado;

    //Relacion N:1 con Revista
    @ManyToOne
    @JoinColumn(name="revista_issn")
    private Revista revista;

    //Relacion con la tabla intermedia
    @OneToMany(mappedBy="articulo", cascade = CascadeType.ALL)
    private List<AutorArticulo> autores;

    public void prepararAutores() {
    if (this.autores != null) {
        for (AutorArticulo aa : this.autores) {
            aa.setArticulo(this);
        }
    }
}
    public String getDoi() {
        return doi;
    }

    public void setDoi(String doi) {
        this.doi = doi;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getResumen() {
        return resumen;
    }

    public void setResumen(String resumen) {
        this.resumen = resumen;
    }

    public LocalDate getFechaRecepcion() {
        return fechaRecepcion;
    }

    public void setFechaRecepcion(LocalDate fechaRecepcion) {
        this.fechaRecepcion = fechaRecepcion;
    }

    public LocalDate getFechaPublicacion() {
        return fechaPublicacion;
    }

    public void setFechaPublicacion(LocalDate fechaPublicacion) {
        this.fechaPublicacion = fechaPublicacion;
    }

    public Short getPaginas() {
        return paginas;
    }

    public void setPaginas(Short paginas) {
        this.paginas = paginas;
    }

    public String getIdioma() {
        return idioma;
    }

    public void setIdioma(String idioma) {
        this.idioma = idioma;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public Revista getRevista() {
        return revista;
    }

    public void setRevista(Revista revista) {
        this.revista = revista;
    }

    public List<AutorArticulo> getAutores() {
        return autores;
    }

    public void setAutores(List<AutorArticulo> autores) {
        this.autores = autores;
    }

    


}
