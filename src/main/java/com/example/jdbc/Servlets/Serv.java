package com.example.jdbc.Servlets;

import com.example.jdbc.Modelo.Persona;
import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

@WebServlet("/listar")
public class Serv extends HttpServlet {


    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        //Obtengo los parametros si me los envia

        // Hablo con el modeo para obtener los datos
            List<Persona> personas = Persona.listar();
        //Envio los datos a la vista
            req.setAttribute("personas",personas);
            req.getRequestDispatcher("index.jsp").forward(req,resp);
    }



    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        super.doPost(req, resp);
    }


}
