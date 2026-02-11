package com.puluche.examenparcialapi.entity;

import jakarta.persistence.*;
import jakarta.persistence.GenerationType;


@Entity
@Table(name = "medicamento")
public class Medicamento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Integer id;

    @Column(name = "nombre", nullable = false, length = 150)
    private String nombre;

    @Column(name = "dosis", nullable = false, length = 50)
    private String dosis;

    @Column(name = "hora", nullable = false, length = 5)
    private String hora; // formato HH:mm

    @Column(name = "frecuencia", nullable = false, length = 50)
    private String frecuencia;

    @Column(name = "notas", length = 255)
    private String notas;

    @Column(name = "activo", nullable = false)
    private Boolean activo;

    // Constructor vacío
    public Medicamento() {
    }

    // Constructor con todos los campos
    public Medicamento(Integer id, String nombre, String dosis, String hora,
                       String frecuencia, String notas, Boolean activo) {
        this.id = id;
        this.nombre = nombre;
        this.dosis = dosis;
        this.hora = hora;
        this.frecuencia = frecuencia;
        this.notas = notas;
        this.activo = activo;
    }

    // Getters y Setters
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDosis() {
        return dosis;
    }

    public void setDosis(String dosis) {
        this.dosis = dosis;
    }

    public String getHora() {
        return hora;
    }

    public void setHora(String hora) {
        this.hora = hora;
    }

    public String getFrecuencia() {
        return frecuencia;
    }

    public void setFrecuencia(String frecuencia) {
        this.frecuencia = frecuencia;
    }

    public String getNotas() {
        return notas;
    }

    public void setNotas(String notas) {
        this.notas = notas;
    }

    public Boolean getActivo() {
        return activo;
    }

    public void setActivo(Boolean activo) {
        this.activo = activo;
    }
}
