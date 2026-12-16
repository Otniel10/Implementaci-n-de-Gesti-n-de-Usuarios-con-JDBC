package com.example.jdbc.Servlets;

import com.example.jdbc.Modelo.Persona;
import jakarta.servlet.http.HttpServletRequest;

final class ParametrosPersona {
    private ParametrosPersona() {}

    static Integer id(String valor) {
        try {
            int id = Integer.parseInt(valor);
            return id > 0 ? id : null;
        } catch (NumberFormatException e) {
            return null;
        }
    }

    static Persona persona(HttpServletRequest request, Integer id) {
        return new Persona(id, limpiar(request.getParameter("nombre")),
                limpiar(request.getParameter("apellido")),
                limpiar(request.getParameter("numero_de_contacto")));
    }

    static String error(Persona persona) {
        if (persona.getNombre().isEmpty() || persona.getApellido().isEmpty()
                || persona.getNumeroDeContacto().isEmpty()) {
            return "Completa todos los campos.";
        }
        if (persona.getNombre().length() > 100 || persona.getApellido().length() > 100
                || persona.getNumeroDeContacto().length() > 20) {
            return "Uno de los campos supera la longitud permitida.";
        }
        if (!persona.getNumeroDeContacto().matches("[0-9+() .-]+")
                || !persona.getNumeroDeContacto().matches(".*[0-9].*")) {
            return "Escribe un número de contacto válido.";
        }
        return null;
    }

    private static String limpiar(String texto) {
        return texto == null ? "" : texto.trim();
    }
}
