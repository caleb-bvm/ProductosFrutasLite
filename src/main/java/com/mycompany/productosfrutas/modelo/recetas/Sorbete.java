package com.mycompany.productosfrutas.modelo.recetas;

import com.mycompany.productosfrutas.modelo.Fruta;
import com.mycompany.productosfrutas.modelo.Ingrediente;
import com.mycompany.productosfrutas.modelo.Receta;
import java.util.ArrayList;
import java.util.List;

/**
 * Sorbete: 1000 g de fruta rinden unos 1600 g de sorbete (bolas de 100 g).
 * Clase HIJA de Receta (herencia).
 */
public class Sorbete extends Receta {

    public Sorbete(Fruta[] frutasCompatibles) {
        // id, nombre, descripción, ícono, rendimiento por kg, tamaño de porción, unidad, nombre de la porción
        super("sorbete", "Sorbete", "Helado ligero de fruta, sin lácteos.",
              "water_drop", 1600, 100, "g", "bolas", frutasCompatibles);
    }

    /** Ingredientes para 1000 g de fruta (sin contar la fruta). */
    @Override
    public List<Ingrediente> getIngredientesBase() {
        List<Ingrediente> ingredientes = new ArrayList<>();
        ingredientes.add(new Ingrediente("Agua", 500, "ml"));
        ingredientes.add(new Ingrediente("Azúcar", 250, "g"));
        ingredientes.add(new Ingrediente("Jugo de limón", 30, "ml"));
        return ingredientes;
    }
}
