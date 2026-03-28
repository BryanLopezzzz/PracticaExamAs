package com.example.sistemadepromociones.model;

import jakarta.persistence.*;

@Entity
@Table(name = "productos")
public class Producto {

    @Id
    private String id;
    private String descripcion;
    private double precio;

    @ManyToOne
    @JoinColumn(name = "categoria_codigo")
    private Categoria categoria;

    @ManyToOne
    @JoinColumn(name = "promocion_codigo")
    private Promocion promocion;

    public Producto() {}

    public Producto(String id, String descripcion, double precio,
                    Categoria categoria, Promocion promocion) {
        this.id = id;
        this.descripcion = descripcion;
        this.precio = precio;
        this.categoria = categoria;
        this.promocion = promocion;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String d) { this.descripcion = d; }
    public double getPrecio() { return precio; }
    public void setPrecio(double precio) { this.precio = precio; }
    public Categoria getCategoria() { return categoria; }
    public void setCategoria(Categoria c) { this.categoria = c; }
    public Promocion getPromocion() { return promocion; }
    public void setPromocion(Promocion p) { this.promocion = p; }
}
