package com.example.jdbc.Servlets;

import com.example.jdbc.Modelo.Persona;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/EliminarPersona")
public class EliminarPersona extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        Integer id = Integer.parseInt(request.getParameter("id"));

        Persona persona = Persona.getById(id);

        if (persona == null) {
            response.sendError(HttpServletResponse.SC_NOT_FOUND);
            return;
        }

        request.setAttribute("persona", persona);

        request.getRequestDispatcher("EliminarPersona.jsp")
               .forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // 1. Obtengo los parámetros
        Integer id = Integer.parseInt(request.getParameter("id"));

        // 2. Hablo con el modelo
        Persona.eliminar(id);

        // 3. Regreso al listado
        response.sendRedirect("listar");
    }
}