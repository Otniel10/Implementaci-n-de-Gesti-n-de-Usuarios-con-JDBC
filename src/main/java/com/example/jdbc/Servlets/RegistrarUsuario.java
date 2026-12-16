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

@WebServlet("/registrar")
public class RegistrarUsuario extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.getRequestDispatcher("RegistrarPersona.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        Persona persona = ParametrosPersona.persona(req, null);
        String error = ParametrosPersona.error(persona);
        if (error == null) {
            try {
                Conexion.crear(persona);
                resp.sendRedirect("listar");
                return;
            } catch (SQLException e) {
                throw new ServletException("No se pudo registrar el contacto.", e);
            }
        }
        req.setAttribute("persona", persona);
        req.setAttribute("error", error);
        resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
        req.getRequestDispatcher("RegistrarPersona.jsp").forward(req, resp);
    }
}
