package com.example.proyecto.model;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;

@Entity
@Table(name = "historial_de_juego")
public class HistorialDeJuego {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idPartida;

    private String juego;
    @Column(name = "monto_apostado")
    private double montoApostado;
    
    @Column(name = "monto_ganado")
    private double montoGanado;
    
    private LocalDateTime fecha;

    @ManyToOne
    @JoinColumn(name = "usuarioid_usuario", nullable = false)
    private Usuario usuario;

    @PrePersist
    protected void onCreate() {
        this.fecha = LocalDateTime.now();
    }

    public HistorialDeJuego() {}

    // Getters y Setters
    public Long getIdPartida() {
         return idPartida; }

    public void setIdPartida(Long idPartida) { 
        this.idPartida = idPartida; }

    public String getJuego() 
    { return juego; }

    public void setJuego(String juego)
     { this.juego = juego; }

    public double getMontoApostado()
     { return montoApostado; }

    public void setMontoApostado(double montoApostado) 
    { this.montoApostado = montoApostado; }
    
    public double getMontoGanado() { return montoGanado; }
    public void setMontoGanado(double montoGanado) { this.montoGanado = montoGanado; }
    public LocalDateTime getFecha() { return fecha; }
    public void setFecha(LocalDateTime fecha) { this.fecha = fecha; }
    public Usuario getUsuario() { return usuario; }
    public void setUsuario(Usuario usuario) { this.usuario = usuario; }
}