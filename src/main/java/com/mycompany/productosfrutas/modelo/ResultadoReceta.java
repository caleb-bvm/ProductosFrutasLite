package com.mycompany.productosfrutas.modelo;

import java.util.List;
import java.util.Locale;

/**
 * El resultado que se muestra al usuario: receta, fruta, ingredientes,
 * porciones y (si escribió el precio) el costo.
 */
public class ResultadoReceta {

    private Receta receta;
    private Fruta fruta;
    private int gramosFruta;
    private List<Ingrediente> ingredientes;
    private double porciones;
    private double precioPorKilo;  // 0 si el usuario no escribió precio

    public ResultadoReceta(Receta receta, Fruta fruta, int gramosFruta,
                           List<Ingrediente> ingredientes, double porciones, double precioPorKilo) {
        this.receta = receta;
        this.fruta = fruta;
        this.gramosFruta = gramosFruta;
        this.ingredientes = ingredientes;
        this.porciones = porciones;
        this.precioPorKilo = precioPorKilo;
    }

    // ---------- Operaciones de costo ----------

    /** Solo mostramos costos si el usuario escribió un precio. */
    public boolean isTieneCosto() {
        return precioPorKilo > 0;
    }

    /** Costo de la fruta = precio por kg x gramos / 1000 */
    public double getCostoFruta() {
        return precioPorKilo * gramosFruta / 1000.0;
    }

    /** Costo de cada porción = costo de la fruta / porciones */
    public double getCostoPorPorcion() {
        return getCostoFruta() / porciones;
    }

    // ---------- Textos a dos decimales (ej: 2.5 -> "2.50") ----------

    private String dosDecimales(double numero) {
        // Locale.US para que siempre salga con punto: "2.50" y no "2,50"
        return String.format(Locale.US, "%.2f", numero);
    }

    public String getPorcionesTexto() {
        return dosDecimales(porciones);
    }

    public String getPrecioPorKiloTexto() {
        return dosDecimales(precioPorKilo);
    }

    public String getCostoFrutaTexto() {
        return dosDecimales(getCostoFruta());
    }

    public String getCostoPorPorcionTexto() {
        return dosDecimales(getCostoPorPorcion());
    }

    // ---------- Getters ----------

    public Receta getReceta() {
        return receta;
    }

    public Fruta getFruta() {
        return fruta;
    }

    public int getGramosFruta() {
        return gramosFruta;
    }

    public List<Ingrediente> getIngredientes() {
        return ingredientes;
    }

    public double getPorciones() {
        return porciones;
    }
}
