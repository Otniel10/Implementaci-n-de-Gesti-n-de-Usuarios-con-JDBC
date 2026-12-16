package com.example.jdbc.Servlets;

import com.example.jdbc.Modelo.Persona;
import com.example.jdbc.BD.Conexion;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/EliminarPersona")
public class EliminarPersona extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Integer id = ParametrosPersona.id(req.getParameter("id"));
        if (id == null) { resp.sendError(HttpServletResponse.SC_BAD_REQUEST); return; }
        try {
            Persona persona = Conexion.buscarPorId(id);
            if (persona == null) { resp.sendError(HttpServletResponse.SC_NOT_FOUND); return; }
            req.setAttribute("persona", persona);
            req.getRequestDispatcher("EliminarPersona.jsp").forward(req, resp);
        } catch (SQLException e) {
            throw new ServletException("No se pudo consultar el contacto.", e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Integer id = ParametrosPersona.id(req.getParameter("id"));
        if (id == null) { resp.sendError(HttpServletResponse.SC_BAD_REQUEST); return; }
        try {
            if (Conexion.eliminar(id) == 0) { resp.sendError(HttpServletResponse.SC_NOT_FOUND); return; }
            resp.sendRedirect("listar");
        } catch (SQLException e) {
            throw new ServletException("No se pudo eliminar el contacto.", e);
        }
    }
}
