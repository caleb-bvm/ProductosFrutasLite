package com.mycompany.productosfrutas.datos;

import com.mycompany.productosfrutas.modelo.Fruta;
import com.mycompany.productosfrutas.modelo.Receta;
import com.mycompany.productosfrutas.modelo.recetas.Batido;
import com.mycompany.productosfrutas.modelo.recetas.Compota;
import com.mycompany.productosfrutas.modelo.recetas.FrutaDeshidratada;
import com.mycompany.productosfrutas.modelo.recetas.HeladoNatural;
import com.mycompany.productosfrutas.modelo.recetas.Jugo;
import com.mycompany.productosfrutas.modelo.recetas.Mermelada;
import com.mycompany.productosfrutas.modelo.recetas.Paleta;
import com.mycompany.productosfrutas.modelo.recetas.Pulpa;
import com.mycompany.productosfrutas.modelo.recetas.Sorbete;
import java.util.ArrayList;
import java.util.List;

/**
 * "Base de datos" en memoria: todas las frutas y recetas guardadas en ARREGLOS.
 * Todo es "static": hay un solo catálogo para toda la aplicación.
 */
public class Catalogo {

    // ---------- Frutas (id, nombre, color) ----------
    private static final Fruta FRESA = new Fruta("fresa", "Fresa", "#E53935");
    private static final Fruta MANGO = new Fruta("mango", "Mango", "#FB8C00");
    private static final Fruta PINA = new Fruta("pina", "Piña", "#F9A825");
    private static final Fruta MARACUYA = new Fruta("maracuya", "Maracuyá", "#8E24AA");
    private static final Fruta MORA = new Fruta("mora", "Mora", "#4527A0");
    private static final Fruta GUANABANA = new Fruta("guanabana", "Guanábana", "#7CB342");
    private static final Fruta PAPAYA = new Fruta("papaya", "Papaya", "#F4511E");

    // Arreglo con todas las frutas
    private static final Fruta[] FRUTAS = {FRESA, MANGO, PINA, MARACUYA, MORA, GUANABANA, PAPAYA};

    // ---------- Recetas: cada una recibe el arreglo de frutas con las que se puede hacer ----------
    private static final Receta[] RECETAS = {
        new Mermelada(new Fruta[]{FRESA, MANGO, PINA, MARACUYA, MORA, PAPAYA}),
        new Jugo(new Fruta[]{FRESA, MANGO, PINA, MARACUYA, MORA, GUANABANA, PAPAYA}),
        new Pulpa(new Fruta[]{FRESA, MANGO, PINA, MARACUYA, MORA, GUANABANA, PAPAYA}),
        // Piña y papaya cortan los lácteos: no van en helado ni batido
        new HeladoNatural(new Fruta[]{FRESA, MANGO, MARACUYA, MORA, GUANABANA}),
        // El maracuyá también corta la leche
        new Batido(new Fruta[]{FRESA, MANGO, MORA, GUANABANA}),
        new Compota(new Fruta[]{FRESA, MANGO, PINA, MORA, PAPAYA}),
        new Sorbete(new Fruta[]{FRESA, MANGO, PINA, MARACUYA, MORA}),
        new Paleta(new Fruta[]{FRESA, MANGO, PINA, MARACUYA, MORA, GUANABANA, PAPAYA}),
        // Solo frutas firmes se pueden cortar en láminas
        new FrutaDeshidratada(new Fruta[]{FRESA, MANGO, PINA, PAPAYA})
    };

    public static Fruta[] getFrutas() {
        return FRUTAS;
    }

    public static Receta[] getRecetas() {
        return RECETAS;
    }

    /** Recorre el arreglo buscando la fruta con ese id. Si no la encuentra devuelve null. */
    public static Fruta buscarFruta(String id) {
        for (int i = 0; i < FRUTAS.length; i++) {
            if (FRUTAS[i].getId().equals(id)) {
                return FRUTAS[i];
            }
        }
        return null;
    }

    /** Recorre el arreglo buscando la receta con ese id. Si no la encuentra devuelve null. */
    public static Receta buscarReceta(String id) {
        for (int i = 0; i < RECETAS.length; i++) {
            if (RECETAS[i].getId().equals(id)) {
                return RECETAS[i];
            }
        }
        return null;
    }

    /** Devuelve solo las recetas que se pueden hacer con la fruta elegida. */
    public static List<Receta> recetasCompatibles(Fruta fruta) {
        List<Receta> compatibles = new ArrayList<>();
        for (int i = 0; i < RECETAS.length; i++) {
            if (RECETAS[i].esCompatibleCon(fruta)) {
                compatibles.add(RECETAS[i]);
            }
        }
        return compatibles;
    }
}
