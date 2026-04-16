package com.editorial.api.model;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import java.io.Serializable;
import java.util.Objects;



@Embeddable
public class AutorArticuloId implements Serializable {
    
    @Column(name = "autor_codigo")
    private Integer autorCodigo;

    @Column(name = "articulo_doi")
    private String articuloDoi;
    
    //Constructores
    public AutorArticuloId(){}

    public AutorArticuloId(Integer autorCodigo, String articuloDoi){
        this.autorCodigo = autorCodigo;
        this.articuloDoi = articuloDoi;
    }

    //Getters y Setters
    public Integer getAutorCodigo() {
        return autorCodigo;
    }

    public void setAutorCodigo(Integer autorCodigo) {
        this.autorCodigo = autorCodigo;
    }

    public String getArticuloDoi() {
        return articuloDoi;
    }

    public void setArticuloDoi(String articuloDoi) {
        this.articuloDoi = articuloDoi;
    }

    @Override
    public boolean equals(Object o){
        if(this == o) return true;
        if(o ==  null || getClass() != o.getClass()) return false;
        AutorArticuloId that = (AutorArticuloId) o;
        return Objects.equals(autorCodigo, that.autorCodigo) &&
               Objects.equals(articuloDoi, that.articuloDoi);
    }

    @Override
    public int hashCode() {
        return Objects.hash(autorCodigo, articuloDoi);
    }

}
