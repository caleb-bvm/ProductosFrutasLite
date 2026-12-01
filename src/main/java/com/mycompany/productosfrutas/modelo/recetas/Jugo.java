package com.mycompany.productosfrutas.modelo.recetas;

import com.mycompany.productosfrutas.modelo.Fruta;
import com.mycompany.productosfrutas.modelo.Ingrediente;
import com.mycompany.productosfrutas.modelo.Receta;
import java.util.ArrayList;
import java.util.List;

/**
 * Jugo natural: 1000 g de fruta rinden unos 2800 ml de jugo (vasos de 250 ml).
 * Clase HIJA de Receta (herencia).
 */
public class Jugo extends Receta {

    public Jugo(Fruta[] frutasCompatibles) {
        // id, nombre, descripción, ícono, rendimiento por kg, tamaño de porción, unidad, nombre de la porción
        super("jugo", "Jugo natural", "Fruta licuada con agua fría.",
              "local_drink", 2800, 250, "ml", "vasos", frutasCompatibles);
    }

    /** Ingredientes para 1000 g de fruta (sin contar la fruta). */
    @Override
    public List<Ingrediente> getIngredientesBase() {
        List<Ingrediente> ingredientes = new ArrayList<>();
        ingredientes.add(new Ingrediente("Agua fría", 2000, "ml"));
        ingredientes.add(new Ingrediente("Azúcar", 150, "g"));
        return ingredientes;
    }
}
