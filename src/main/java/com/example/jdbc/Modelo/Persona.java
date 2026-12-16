package com.example.jdbc.Modelo;

import java.io.Serializable;

public class Persona implements Serializable {
    private static final long serialVersionUID = 1L;
    private Integer id;
    private String nombre;
    private String apellido;
    private String numeroDeContacto;

    public Persona() {}
    public Persona(Integer id, String nombre, String apellido, String numeroDeContacto) {
        this.id = id;
        this.nombre = nombre;
        this.apellido = apellido;
        this.numeroDeContacto = numeroDeContacto;
    }
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getApellido() { return apellido; }
    public void setApellido(String apellido) { this.apellido = apellido; }
    public String getNumeroDeContacto() { return numeroDeContacto; }
    public void setNumeroDeContacto(String numeroDeContacto) { this.numeroDeContacto = numeroDeContacto; }
}
