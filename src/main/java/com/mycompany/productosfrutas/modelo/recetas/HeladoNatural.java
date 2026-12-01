package com.mycompany.productosfrutas.modelo.recetas;

import com.mycompany.productosfrutas.modelo.Fruta;
import com.mycompany.productosfrutas.modelo.Ingrediente;
import com.mycompany.productosfrutas.modelo.Receta;
import java.util.ArrayList;
import java.util.List;

/**
 * Helado natural: 1000 g de fruta rinden unos 1800 g de helado (bolas de 100 g).
 * Clase HIJA de Receta (herencia).
 */
public class HeladoNatural extends Receta {

    public HeladoNatural(Fruta[] frutasCompatibles) {
        // id, nombre, descripción, ícono, rendimiento por kg, tamaño de porción, unidad, nombre de la porción
        super("helado", "Helado natural", "Cremoso, batido y congelado.",
              "icecream", 1800, 100, "g", "bolas", frutasCompatibles);
    }

    /** Ingredientes para 1000 g de fruta (sin contar la fruta). */
    @Override
    public List<Ingrediente> getIngredientesBase() {
        List<Ingrediente> ingredientes = new ArrayList<>();
        ingredientes.add(new Ingrediente("Crema de leche", 500, "ml"));
        ingredientes.add(new Ingrediente("Leche condensada", 400, "g"));
        return ingredientes;
    }
}
