package com.example.proyecto.model;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table; 

@Entity
@Table(name = "productos")
public class Producto {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; 

    @Column(nullable = false)
    private String nombre;

    @Column(nullable = false)
    private double precio;

    @Column(nullable = false)
    private Integer cantidad; 

    @Column(length = 500)
    private String descripcion;

    private String categoria;
    private String imagenUrl; 

    @OneToMany(mappedBy = "producto", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<UsuarioProducto> usuariosVinculados;

    // Constructor vacío obligatorio
    public Producto() {}

    public Producto(String nombre, double precio, Integer cantidad, String descripcion, String categoria) {
        this.nombre = nombre;
        this.precio = precio;
        this.cantidad = cantidad;
        this.descripcion = descripcion;
        this.categoria = categoria;
    }

    // --- GETTERS Y SETTERS CORREGIDOS ---
    public Long getId() { 
        return id;
    }
    public void setId(Long id) { 
        this.id = id;
    }
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public double getPrecio() {
        return precio;
    }
    public void setPrecio(double precio) {
        this.precio = precio;
    }
    public Integer getCantidad() { 
        return cantidad;
    }
    public void setCantidad(Integer cantidad) { 
        this.cantidad = cantidad;
    }
    public String getDescripcion() {
        return descripcion;
    }
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
    public String getCategoria() {
        return categoria;
    }
    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }
    public String getImagenUrl() {
        return imagenUrl;
    }
    public void setImagenUrl(String imagenUrl) {
        this.imagenUrl = imagenUrl;
    }

    public List<UsuarioProducto> getUsuariosVinculados() {
        return usuariosVinculados;
    }
    public void setUsuariosVinculados(List<UsuarioProducto> usuariosVinculados) {
        this.usuariosVinculados = usuariosVinculados;
    }
}