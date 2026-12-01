package com.mycompany.productosfrutas.modelo.recetas;

import com.mycompany.productosfrutas.modelo.Fruta;
import com.mycompany.productosfrutas.modelo.Ingrediente;
import com.mycompany.productosfrutas.modelo.Receta;
import java.util.ArrayList;
import java.util.List;

/**
 * Batido: 1000 g de fruta rinden unos 3300 ml de batido (vasos de 300 ml).
 * Clase HIJA de Receta (herencia).
 */
public class Batido extends Receta {

    public Batido(Fruta[] frutasCompatibles) {
        // id, nombre, descripción, ícono, rendimiento por kg, tamaño de porción, unidad, nombre de la porción
        super("batido", "Batido", "Fruta licuada con leche y hielo.",
              "blender", 3300, 300, "ml", "vasos", frutasCompatibles);
    }

    /** Ingredientes para 1000 g de fruta (sin contar la fruta). */
    @Override
    public List<Ingrediente> getIngredientesBase() {
        List<Ingrediente> ingredientes = new ArrayList<>();
        ingredientes.add(new Ingrediente("Leche fría", 2000, "ml"));
        ingredientes.add(new Ingrediente("Azúcar", 80, "g"));
        ingredientes.add(new Ingrediente("Hielo", 300, "g"));
        return ingredientes;
    }
}
