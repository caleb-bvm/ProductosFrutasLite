package com.mycompany.productosfrutas.controlador;

import com.mycompany.productosfrutas.datos.Catalogo;
import com.mycompany.productosfrutas.modelo.Fruta;
import com.mycompany.productosfrutas.modelo.Receta;
import com.mycompany.productosfrutas.modelo.ResultadoReceta;
import com.mycompany.productosfrutas.validacion.ValidacionException;
import com.mycompany.productosfrutas.validacion.Validador;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * Flujo 2 "Quiero una receta":  Receta -> Fruta y porciones -> Receta completa
 *
 * GET  /por-receta                -> Paso 1: lista de recetas
 * GET  /por-receta?receta=helado  -> Paso 2: formulario de fruta y porciones
 * POST /por-receta                -> Valida, calcula y muestra el resultado
 */
@WebServlet("/por-receta")
public class PorRecetaServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        Receta receta = Catalogo.buscarReceta(request.getParameter("receta"));

        if (receta == null) {
            mostrarPaso1(request, response);         // Todavía no eligió receta
        } else {
            mostrarPaso2(request, response, receta); // Ya eligió receta
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            // 1) Leemos y validamos lo que escribió el usuario
            Receta receta = Validador.validarReceta(request.getParameter("receta"));
            Fruta fruta = Validador.validarFruta(request.getParameter("fruta"));
            Validador.validarCompatibilidad(receta, fruta);
            int porciones = Validador.validarPorciones(request.getParameter("porciones"));
            double precio = Validador.validarPrecio(request.getParameter("precio"));

            // 2) Calculamos
            ResultadoReceta resultado = receta.calcularPorPorciones(fruta, porciones, precio);

            // 3) Mandamos el resultado a la página
            request.setAttribute("resultado", resultado);
            request.setAttribute("porcionesPedidas", porciones);
            request.setAttribute("urlVolver", "por-receta?receta=" + receta.getId());
            request.getRequestDispatcher("/WEB-INF/vistas/resultado.jsp").forward(request, response);

        } catch (ValidacionException e) {
            // Algo estaba mal: volvemos al formulario mostrando el mensaje de error
            request.setAttribute("error", e.getMessage());
            doGet(request, response);
        }
    }

    // ---------- Métodos de apoyo: preparan los datos de cada página ----------

    private void mostrarPaso1(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setAttribute("recetas", Catalogo.getRecetas());
        request.getRequestDispatcher("/WEB-INF/vistas/porReceta-paso1.jsp").forward(request, response);
    }

    private void mostrarPaso2(HttpServletRequest request, HttpServletResponse response, Receta receta)
            throws ServletException, IOException {
        request.setAttribute("receta", receta);
        request.setAttribute("porcionesMin", Validador.PORCIONES_MIN);
        request.setAttribute("porcionesMax", Validador.PORCIONES_MAX);
        request.getRequestDispatcher("/WEB-INF/vistas/porReceta-paso2.jsp").forward(request, response);
    }
}
