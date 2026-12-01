package com.mycompany.productosfrutas.modelo.recetas;

import com.mycompany.productosfrutas.modelo.Fruta;
import com.mycompany.productosfrutas.modelo.Ingrediente;
import com.mycompany.productosfrutas.modelo.Receta;
import java.util.ArrayList;
import java.util.List;

/**
 * Fruta deshidratada: Al perder el agua, 1000 g de fruta rinden solo 150 g (bolsitas de 30 g).
 * Clase HIJA de Receta (herencia).
 */
public class FrutaDeshidratada extends Receta {

    public FrutaDeshidratada(Fruta[] frutasCompatibles) {
        // id, nombre, descripción, ícono, rendimiento por kg, tamaño de porción, unidad, nombre de la porción
        super("deshidratada", "Fruta deshidratada", "Láminas secas al horno, tipo snack.",
              "wb_sunny", 150, 30, "g", "bolsitas", frutasCompatibles);
    }

    /** Ingredientes para 1000 g de fruta (sin contar la fruta). */
    @Override
    public List<Ingrediente> getIngredientesBase() {
        List<Ingrediente> ingredientes = new ArrayList<>();
        ingredientes.add(new Ingrediente("Jugo de limón", 20, "ml"));
        return ingredientes;
    }
}
