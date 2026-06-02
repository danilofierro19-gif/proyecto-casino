package com.example.proyecto.model;

import java.time.LocalDateTime;
import java.util.List; // Importación limpia para las listas

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany; // Cambiamos ManyToMany por OneToMany
import jakarta.persistence.CascadeType;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;

@Entity
@Table(name = "usuario")
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idUsuario;

    private String nombre;
    private String apellido;

    @Column(unique = true, nullable = false)
    private String correo;

    @Column(nullable = false)
    private String contrasena;

    @Column(name = "saldos_creditos")
    private double saldosCreditos;

    @Column(name = "fecha_registro")
    private LocalDateTime fechaRegistro;

   
    @OneToMany(mappedBy = "usuario", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<UsuarioProducto> productosVinculados;

    // Ejecuta esto antes de insertar para poner la fecha actual
    @PrePersist
    protected void onCreate() {
        this.fechaRegistro = LocalDateTime.now();
    }

    // Constructor vacío obligatorio para JPA
    public Usuario() {}

    // --- GETTERS Y SETTERS ---
    public Long getIdUsuario() { 
        return idUsuario; 
    }

    public void setIdUsuario(Long idUsuario) {
         this.idUsuario = idUsuario; 
    }

    public String getNombre() { 
        return nombre; 
    }

    public void setNombre(String nombre) { 
        this.nombre = nombre; 
    }

    public String getApellido() {
         return apellido; 
    }

    public void setApellido(String apellido) { 
        this.apellido = apellido; 
    }

    public String getCorreo() { 
        return correo; 
    }

    public void setCorreo(String correo) { 
        this.correo = correo; 
    }

    public String getContrasena() { 
        return contrasena; 
    }

    public void setContrasena(String contrasena) { 
        this.contrasena = contrasena; 
    }

    public double getSaldosCreditos() { 
        return saldosCreditos; 
    }
    
    public void setSaldosCreditos(double saldosCreditos) {
         this.saldosCreditos = saldosCreditos; 
    }

    public LocalDateTime getFechaRegistro() { 
        return fechaRegistro; 
    }

    public void setFechaRegistro(LocalDateTime fechaRegistro) { 
        this.fechaRegistro = fechaRegistro; 
    }

    // Getter y Setter de la nueva lista intermedia
    public List<UsuarioProducto> getProductosVinculados() {
        return productosVinculados;
    }

    public void setProductosVinculados(List<UsuarioProducto> productosVinculados) {
        this.productosVinculados = productosVinculados;
    }
}