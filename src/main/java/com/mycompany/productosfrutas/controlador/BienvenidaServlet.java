package com.mycompany.productosfrutas.controlador;

import com.mycompany.productosfrutas.validacion.ValidacionException;
import com.mycompany.productosfrutas.validacion.Validador;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * Formulario de bienvenida: pide el nombre del usuario y lo guarda en la sesión
 * para saludarlo en todas las páginas.
 *
 * POST /bienvenida -> valida el nombre (solo texto) y lo guarda
 * GET  /bienvenida -> borra el nombre guardado ("Cambiar nombre")
 */
@WebServlet("/bienvenida")
public class BienvenidaServlet extends HttpServlet {



    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            String nombre = Validador.validarNombre(request.getParameter("nombre"));
            request.getSession().setAttribute("nombreUsuario", nombre);
            response.sendRedirect(request.getContextPath() + "/");
        } catch (ValidacionException e) {
            // Volvemos al inicio mostrando el error y conservando lo escrito
            request.setAttribute("error", e.getMessage());
            request.getRequestDispatcher("/index.jsp").forward(request, response);
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getSession().removeAttribute("nombreUsuario");
        response.sendRedirect(request.getContextPath() + "/");
    }
}
