package com.example.sistemadepromociones.model;

import jakarta.persistence.*;

@Entity
@Table(name = "promociones")
public class Promocion {

    @Id
    private String codigo;       // "P1", "P2", "P3"
    private String descripcion;  // "Sin Promoción", "Descuento 10%", "2x3"

    // Este campo activa el Strategy correcto en el Service
    private String tipoEstrategia; // "SIN_PROMOCION" | "DESCUENTO_10" | "DOS_X_TRES"

    public Promocion() {}
    public Promocion(String codigo, String descripcion, String tipoEstrategia) {
        this.codigo = codigo;
        this.descripcion = descripcion;
        this.tipoEstrategia = tipoEstrategia;
    }

    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
    public String getTipoEstrategia() { return tipoEstrategia; }
    public void setTipoEstrategia(String t) { this.tipoEstrategia = t; }
}
