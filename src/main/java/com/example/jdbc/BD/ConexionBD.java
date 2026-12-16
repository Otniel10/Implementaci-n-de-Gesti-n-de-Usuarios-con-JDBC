package com.example.jdbc.BD;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionBD {

    // Driver de MySQL Connector/J (mysql-connector-j)
    private static final String DRIVER = "com.mysql.cj.jdbc.Driver";

    // Se leen de variables de entorno; si no existen se usan valores locales por defecto.
    private static final String URL = getEnv("DB_URL",
            "jdbc:mysql://localhost:3306/jdbc?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC");
    private static final String USER = getEnv("DB_USER", "root");
    private static final String PASSWORD = getEnv("DB_PASSWORD", "");

    static {
        try {
            // En Tomcat es recomendable registrar el driver de forma explicita
            Class.forName(DRIVER);
        } catch (ClassNotFoundException e) {
            throw new ExceptionInInitializerError(
                    "No se encontro el driver MySQL (" + DRIVER + "). Revisa la dependencia mysql-connector-j en el pom.xml");
        }
    }

    private ConexionBD() {
    }

    public static Connection obtenerConexion() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    private static String getEnv(String nombre, String porDefecto) {
        String valor = System.getenv(nombre);
        return (valor == null || valor.trim().isEmpty()) ? porDefecto : valor;
    }
}
