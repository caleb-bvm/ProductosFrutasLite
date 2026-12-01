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
 * Flujo 1 "Tengo fruta":  Fruta -> Gramos y receta -> Ingredientes
 *
 * GET  /por-fruta              -> Paso 1: lista de frutas
 * GET  /por-fruta?fruta=mango  -> Paso 2: formulario de gramos y receta
 * POST /por-fruta              -> Valida, calcula y muestra el resultado
 */
@WebServlet("/por-fruta")
public class PorFrutaServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        Fruta fruta = Catalogo.buscarFruta(request.getParameter("fruta"));

        if (fruta == null) {
            mostrarPaso1(request, response);        // Todavía no eligió fruta
        } else {
            mostrarPaso2(request, response, fruta); // Ya eligió fruta
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            // 1) Leemos y validamos lo que escribió el usuario
            Fruta fruta = Validador.validarFruta(request.getParameter("fruta"));
            int gramos = Validador.validarGramos(request.getParameter("gramos"));
            Receta receta = Validador.validarReceta(request.getParameter("receta"));
            Validador.validarCompatibilidad(receta, fruta);
            double precio = Validador.validarPrecio(request.getParameter("precio"));

            // 2) Calculamos
            ResultadoReceta resultado = receta.calcularPorGramos(fruta, gramos, precio);

            // 3) Mandamos el resultado a la página
            request.setAttribute("resultado", resultado);
            request.setAttribute("urlVolver", "por-fruta?fruta=" + fruta.getId());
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
        request.setAttribute("frutas", Catalogo.getFrutas());
        request.getRequestDispatcher("/WEB-INF/vistas/porFruta-paso1.jsp").forward(request, response);
    }

    private void mostrarPaso2(HttpServletRequest request, HttpServletResponse response, Fruta fruta)
            throws ServletException, IOException {
        request.setAttribute("fruta", fruta);
        request.setAttribute("recetas", Catalogo.recetasCompatibles(fruta));
        request.setAttribute("gramosMin", Validador.GRAMOS_MIN);
        request.setAttribute("gramosMax", Validador.GRAMOS_MAX);
        request.getRequestDispatcher("/WEB-INF/vistas/porFruta-paso2.jsp").forward(request, response);
    }
}
