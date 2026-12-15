package com.example.jdbc.Modelo;


import com.example.jdbc.BD.ConexionBD;

import java.io.Serializable;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Persona implements Serializable {
    private Integer id;
    private String nombre;
    private String apellido;
    private String cedula;
    private static final long serialVersionUID = 1L;


    public Persona() {
    }

    public Persona(Integer id, String nombre,String apellido, String cedula) {
        this.id = id;
        this.nombre = nombre;
        this.apellido = apellido;
        this.cedula = cedula;
    }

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

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getCedula() {
        return cedula;
    }

    public void setCedula(String cedula) {
        this.cedula = cedula;
    }





    public static void addPersona(Persona persona){
        String _SQL_INSERT = "INSERT INTO persona (nombre, apellido, cedula) VALUES (?, ?, ?)";

        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(_SQL_INSERT)) {

            ps.setString(1, persona.getNombre());
            ps.setString(2, persona.getApellido());
            ps.setString(3, persona.getCedula());

            ps.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }
    public static List<Persona> listar() {

        try {
            List<Persona> personas = new ArrayList<>();
            String _SQL_GET_ALL = "SELECT * FROM persona;";
            Connection conexion = ConexionBD.obtenerConexion();
            PreparedStatement ps = conexion.prepareStatement(_SQL_GET_ALL);
            ResultSet rs = ps.executeQuery();

            while(rs.next()){
                personas.add(new Persona(rs.getInt("id"),rs.getString("nombre"),rs.getString("apellido"),rs.getString("cedula")));
            }
            return personas;
        } catch (SQLException e) {
            throw new RuntimeException(e);

        }



    }


}