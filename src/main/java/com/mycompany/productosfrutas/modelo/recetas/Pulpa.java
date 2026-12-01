package com.mycompany.productosfrutas.modelo.recetas;

import com.mycompany.productosfrutas.modelo.Fruta;
import com.mycompany.productosfrutas.modelo.Ingrediente;
import com.mycompany.productosfrutas.modelo.Receta;
import java.util.ArrayList;
import java.util.List;

/**
 * Pulpa congelada: 1000 g de fruta rinden unos 950 g de pulpa (bolsas de 250 g).
 * Clase HIJA de Receta (herencia).
 */
public class Pulpa extends Receta {

    public Pulpa(Fruta[] frutasCompatibles) {
        // id, nombre, descripción, ícono, rendimiento por kg, tamaño de porción, unidad, nombre de la porción
        super("pulpa", "Pulpa congelada", "Fruta triturada lista para congelar.",
              "kitchen", 950, 250, "g", "bolsas", frutasCompatibles);
    }

    /** Ingredientes para 1000 g de fruta (sin contar la fruta). */
    @Override
    public List<Ingrediente> getIngredientesBase() {
        List<Ingrediente> ingredientes = new ArrayList<>();
        ingredientes.add(new Ingrediente("Jugo de limón", 15, "ml"));
        return ingredientes;
    }
}
