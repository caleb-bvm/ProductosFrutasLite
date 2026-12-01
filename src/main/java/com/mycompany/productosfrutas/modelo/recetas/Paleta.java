package com.mycompany.productosfrutas.modelo.recetas;

import com.mycompany.productosfrutas.modelo.Fruta;
import com.mycompany.productosfrutas.modelo.Ingrediente;
import com.mycompany.productosfrutas.modelo.Receta;
import java.util.ArrayList;
import java.util.List;

/**
 * Paleta helada: 1000 g de fruta rinden unos 1300 ml (moldes de 80 ml).
 * Clase HIJA de Receta (herencia).
 */
public class Paleta extends Receta {

    public Paleta(Fruta[] frutasCompatibles) {
        // id, nombre, descripción, ícono, rendimiento por kg, tamaño de porción, unidad, nombre de la porción
        super("paleta", "Paleta helada", "Fruta licuada y congelada en moldes.",
              "ac_unit", 1300, 80, "ml", "paletas", frutasCompatibles);
    }

    /** Ingredientes para 1000 g de fruta (sin contar la fruta). */
    @Override
    public List<Ingrediente> getIngredientesBase() {
        List<Ingrediente> ingredientes = new ArrayList<>();
        ingredientes.add(new Ingrediente("Agua", 300, "ml"));
        ingredientes.add(new Ingrediente("Azúcar", 100, "g"));
        return ingredientes;
    }
}
