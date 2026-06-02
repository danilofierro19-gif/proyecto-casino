package com.example.proyecto.model;

import jakarta.persistence.*;

@Entity
@Table(name = "usuario_Producto")
public class UsuarioProducto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Relación de Muchos a Uno con Usuario
    @ManyToOne
    @JoinColumn(name = "usuarioid_usuario", nullable = false)
    private Usuario usuario;

    // Relación de Muchos a Uno con Producto
    @ManyToOne
    @JoinColumn(name = "Productoid_producto", nullable = false)
    private Producto producto;

    

    public UsuarioProducto() {}

    public UsuarioProducto(Usuario usuario, Producto producto) {
        this.usuario = usuario;
        this.producto = producto;
    }

    // --- GETTERS Y SETTERS ---
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Usuario getUsuario() { return usuario; }
    public void setUsuario(Usuario usuario) { this.usuario = usuario; }

    public Producto getProducto() { return producto; }
    public void setProducto(Producto producto) { this.producto = producto; }
}