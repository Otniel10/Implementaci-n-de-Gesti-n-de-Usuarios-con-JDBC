package com.example.jdbc.Servlets;

import com.example.jdbc.Modelo.Persona;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/ActualizarPersona")
public class ActualizarPersona extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // 1. Obtengo los parámetros
        Integer id = Integer.parseInt(request.getParameter("id"));

        // 2. Hablo con el modelo
        Persona enviada = Persona.getById(id);

        if (enviada == null) {
            response.sendError(HttpServletResponse.SC_NOT_FOUND);
            return;
        }

        // 3. Envío los datos a la vista
        request.setAttribute("persona", enviada);

        request.getRequestDispatcher("ActualizarPersona.jsp")
               .forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        // 1. Obtengo los parámetros
        Integer id = Integer.parseInt(request.getParameter("id"));
        String nombre = request.getParameter("nombre");
        String apellido = request.getParameter("apellido");
        String cedula = request.getParameter("cedula");

        // 2. Hablo con el modelo
        Persona persona = new Persona(id, nombre, apellido, cedula);

        Persona.update(persona);

        // 3. Regreso al listado
        response.sendRedirect("listar");
    }
}