/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package cl.iplacex.myconstruccion;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(name = "LoginServlet", urlPatterns = {"/login"})
public class LoginServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Obtener parámetros del formulario
        String usuario = request.getParameter("usuario");
        String password = request.getParameter("password");

        // *** IMPORTANTE ***
        // Aquí en un escenario real iría la validación contra la BD MySQL/MariaDB.
        // Para la EVA, lo dejaremos REFERENCIAL con una validación simple.

        if ("admin".equals(usuario) && "1234".equals(password)) {
            // Login "correcto" de ejemplo
            // Podríamos redirigir a una página de bienvenida
            response.sendRedirect("index.jsp");
        } else {
            // Login incorrecto de ejemplo
            response.sendRedirect("login.jsp?error=1");
        }
    }

}