package com.miapp.servlets;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class ValidarCodigoServlet extends HttpServlet {

    // Datos de conexión a MySQL (ajusta tu base de datos)
    private final String URL = "jdbc:mysql://localhost:3306/validacion_firmas";
    private final String USER = "root";
    private final String PASS = "Samy12345";

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String codigo = request.getParameter("codigo");
        boolean existe = false;

        try {

            // Cargar driver de MySQL
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Conexión a la BD
            Connection con = DriverManager.getConnection(URL, USER, PASS);

            // Consulta SQL
            PreparedStatement ps = con.prepareStatement(
                "SELECT * FROM codigos WHERE codigo = ?"
            );
            ps.setString(1, codigo);

            ResultSet rs = ps.executeQuery();
            existe = rs.next(); // true si encuentra un registro

            con.close();

        } catch (Exception e) {
            throw new ServletException("Error al consultar la base de datos", e);
        }

        // Enviar datos a resultado.jsp
        request.setAttribute("codigo", codigo);
        request.setAttribute("existe", existe);

        request.getRequestDispatcher("resultado.jsp")
               .forward(request, response);
    }
}
