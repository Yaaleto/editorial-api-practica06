package com.editorial.api.model;

import com.fasterxml.jackson.annotation.*;
import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "autor")
public class Autor {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer codigo;

    private String nombre;

    @Column(name = "correo_electronico")
    private String correoElectronico;

    private String afiliacion;

    @Column(name = "pais_origen")
    private String paisOrigen;

    @Column(name = "resumen_biografico")
    private String resumenBiografico;

    //Relacion con la tabla intermedia
    @OneToMany(mappedBy="autor")
    @JsonIgnore
    private List<AutorArticulo> articulos;

    public Integer getCodigo() {
        return codigo;
    }

    public void setCodigo(Integer codigo) {
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCorreoElectronico() {
        return correoElectronico;
    }

    public void setCorreoElectronico(String correoElectronico) {
        this.correoElectronico = correoElectronico;
    }

    public String getAfiliacion() {
        return afiliacion;
    }

    public void setAfiliacion(String afiliacion) {
        this.afiliacion = afiliacion;
    }

    public String getPaisOrigen() {
        return paisOrigen;
    }

    public void setPaisOrigen(String paisOrigen) {
        this.paisOrigen = paisOrigen;
    }

    public String getResumenBiografico() {
        return resumenBiografico;
    }

    public void setResumenBiografico(String resumenBiografico) {
        this.resumenBiografico = resumenBiografico;
    }

    public List<AutorArticulo> getArticulos() {
        return articulos;
    }

    public void setArticulos(List<AutorArticulo> articulos) {
        this.articulos = articulos;
    }

    

    
}
