package com.mycompany.productosfrutas.modelo.recetas;

import com.mycompany.productosfrutas.modelo.Fruta;
import com.mycompany.productosfrutas.modelo.Ingrediente;
import com.mycompany.productosfrutas.modelo.Receta;
import java.util.ArrayList;
import java.util.List;

/**
 * Compota: 1000 g de fruta rinden unos 1000 g de compota (potes de 125 g).
 * Clase HIJA de Receta (herencia).
 */
public class Compota extends Receta {

    public Compota(Fruta[] frutasCompatibles) {
        // id, nombre, descripción, ícono, rendimiento por kg, tamaño de porción, unidad, nombre de la porción
        super("compota", "Compota", "Fruta cocida en trozos con canela.",
              "soup_kitchen", 1000, 125, "g", "potes", frutasCompatibles);
    }

    /** Ingredientes para 1000 g de fruta (sin contar la fruta). */
    @Override
    public List<Ingrediente> getIngredientesBase() {
        List<Ingrediente> ingredientes = new ArrayList<>();
        ingredientes.add(new Ingrediente("Agua", 250, "ml"));
        ingredientes.add(new Ingrediente("Azúcar", 150, "g"));
        ingredientes.add(new Ingrediente("Rama de canela", 2, "unid."));
        return ingredientes;
    }
}
