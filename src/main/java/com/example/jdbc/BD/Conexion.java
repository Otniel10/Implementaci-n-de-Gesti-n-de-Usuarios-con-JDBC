package com.example.jdbc.BD;

import com.example.jdbc.Modelo.Persona;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/** Centraliza la conexión y las operaciones JDBC de las personas. */
public class Conexion {
    private static final String URL = getEnv("DB_URL",
            "jdbc:mysql://localhost:3306/personas?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC");
    private static final String USER = getEnv("DB_USER", "root");
    private static final String PASSWORD = getEnv("DB_PASSWORD", "");

    static {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new ExceptionInInitializerError("No se encontró el controlador MySQL JDBC.");
        }
    }
    private Conexion() {}

    public static Connection obtenerConexion() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
    public static void crear(Persona persona) throws SQLException {
        String sql = "INSERT INTO persona (nombre, apellido, numero_de_contacto) VALUES (?, ?, ?)";
        try (Connection conexion = obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(sql)) {
            ps.setString(1, persona.getNombre());
            ps.setString(2, persona.getApellido());
            ps.setString(3, persona.getNumeroDeContacto());
            ps.executeUpdate();
        }
    }
    public static List<Persona> listar() throws SQLException {
        List<Persona> personas = new ArrayList<>();
        String sql = "SELECT id, nombre, apellido, numero_de_contacto FROM persona ORDER BY id";
        try (Connection conexion = obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) personas.add(desdeFila(rs));
        }
        return personas;
    }
    public static Persona buscarPorId(int id) throws SQLException {
        String sql = "SELECT id, nombre, apellido, numero_de_contacto FROM persona WHERE id = ?";
        try (Connection conexion = obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? desdeFila(rs) : null;
            }
        }
    }
    public static int actualizar(Persona persona) throws SQLException {
        String sql = "UPDATE persona SET nombre = ?, apellido = ?, numero_de_contacto = ? WHERE id = ?";
        try (Connection conexion = obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(sql)) {
            ps.setString(1, persona.getNombre());
            ps.setString(2, persona.getApellido());
            ps.setString(3, persona.getNumeroDeContacto());
            ps.setInt(4, persona.getId());
            return ps.executeUpdate();
        }
    }
    public static int eliminar(int id) throws SQLException {
        String sql = "DELETE FROM persona WHERE id = ?";
        try (Connection conexion = obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate();
        }
    }
    private static Persona desdeFila(ResultSet rs) throws SQLException {
        return new Persona(rs.getInt("id"), rs.getString("nombre"),
                rs.getString("apellido"), rs.getString("numero_de_contacto"));
    }
    private static String getEnv(String nombre, String porDefecto) {
        String valor = System.getenv(nombre);
        return valor == null || valor.trim().isEmpty() ? porDefecto : valor;
    }
}
