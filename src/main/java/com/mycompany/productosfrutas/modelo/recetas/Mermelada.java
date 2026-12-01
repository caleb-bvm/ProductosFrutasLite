package com.mycompany.productosfrutas.modelo.recetas;

import com.mycompany.productosfrutas.modelo.Fruta;
import com.mycompany.productosfrutas.modelo.Ingrediente;
import com.mycompany.productosfrutas.modelo.Receta;
import java.util.ArrayList;
import java.util.List;

/**
 * Mermelada: 1000 g de fruta rinden unos 1100 g de mermelada (frascos de 250 g).
 * Clase HIJA de Receta (herencia).
 */
public class Mermelada extends Receta {

    public Mermelada(Fruta[] frutasCompatibles) {
        // id, nombre, descripción, ícono, rendimiento por kg, tamaño de porción, unidad, nombre de la porción
        super("mermelada", "Mermelada", "Untable dulce cocido a fuego lento.",
              "breakfast_dining", 1100, 250, "g", "frascos", frutasCompatibles);
    }

    /** Ingredientes para 1000 g de fruta (sin contar la fruta). */
    @Override
    public List<Ingrediente> getIngredientesBase() {
        List<Ingrediente> ingredientes = new ArrayList<>();
        ingredientes.add(new Ingrediente("Azúcar", 600, "g"));
        ingredientes.add(new Ingrediente("Jugo de limón", 30, "ml"));
        return ingredientes;
    }
}
