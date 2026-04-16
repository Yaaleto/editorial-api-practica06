package com.editorial.api.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;


@Entity
@Table(name = "autor_articulo")
public class AutorArticulo {

    @EmbeddedId
    private AutorArticuloId id = new AutorArticuloId();

    @ManyToOne
    @MapsId("autorCodigo")
    @JoinColumn(name = "autor_codigo")
    private Autor autor;

    @ManyToOne
    @MapsId("articuloDoi")
    @JoinColumn(name = "articulo_doi")
    @JsonIgnore //Opcional: dependiendo de si quieres que al pedir el articulo se muestre todo el detalle del autor
    private Articulo articulo;

    @Column(name = "orden_autoria")
    private Byte ordenAutoria;

    @Column(name = "es_corresponsal")
    private Boolean esCorresponsal;

    public AutorArticuloId getId() {
        return id;
    }

    public void setId(AutorArticuloId id) {
        this.id = id;
    }

    public Autor getAutor() {
        return autor;
    }

    public void setAutor(Autor autor) {
        this.autor = autor;
    }

    public Articulo getArticulo() {
        return articulo;
    }

    public void setArticulo(Articulo articulo) {
        this.articulo = articulo;
    }

    public Byte getOrdenAutoria() {
        return ordenAutoria;
    }

    public void setOrdenAutoria(Byte ordenAutoria) {
        this.ordenAutoria = ordenAutoria;
    }

    public Boolean getEsCorresponsal() {
        return esCorresponsal;
    }

    public void setEsCorresponsal(Boolean esCorresponsal) {
        this.esCorresponsal = esCorresponsal;
    }

    
}
