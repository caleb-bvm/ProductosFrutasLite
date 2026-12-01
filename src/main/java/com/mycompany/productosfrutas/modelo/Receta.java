package com.mycompany.productosfrutas.modelo;

import java.util.ArrayList;
import java.util.List;

/**
 * Clase PADRE (abstracta) de todas las recetas.
 *
 * Idea principal: cada receta dice qué ingredientes lleva para 1000 g (1 kg) de fruta.
 * Si el usuario tiene otra cantidad, se usa una REGLA DE TRES.
 *
 * Ejemplo con Mermelada (1 kg de fruta lleva 600 g de azúcar):
 *   500 g de fruta  ->  600 x 500 / 1000 = 300 g de azúcar
 */
public abstract class Receta {

    private String id;
    private String nombre;
    private String descripcion;
    private String icono;             // Nombre del ícono (Material Symbols)
    private int rendimientoPorKilo;   // Cuánto producto sale con 1 kg de fruta (ej: 1100 g)
    private int tamanoPorcion;        // Tamaño de una porción (ej: 250 g)
    private String unidadPorcion;     // "g" o "ml"
    private String nombrePorcion;     // En plural (ej: "frascos")
    private Fruta[] frutasCompatibles;

    public Receta(String id, String nombre, String descripcion, String icono,
                  int rendimientoPorKilo, int tamanoPorcion, String unidadPorcion,
                  String nombrePorcion, Fruta[] frutasCompatibles) {
        this.id = id;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.icono = icono;
        this.rendimientoPorKilo = rendimientoPorKilo;
        this.tamanoPorcion = tamanoPorcion;
        this.unidadPorcion = unidadPorcion;
        this.nombrePorcion = nombrePorcion;
        this.frutasCompatibles = frutasCompatibles;
    }

    /**
     * Método ABSTRACTO (polimorfismo): cada receta hija (Mermelada, Jugo, ...)
     * escribe su propia lista de ingredientes para 1 kg de fruta, sin contar la fruta.
     */
    public abstract List<Ingrediente> getIngredientesBase();

    // ---------- Flujo 1: "Tengo fruta" (el usuario da los gramos) ----------

    public ResultadoReceta calcularPorGramos(Fruta fruta, int gramosFruta, double precioPorKilo) {
        List<Ingrediente> ingredientes = new ArrayList<>();

        // 1) La fruta va primero en la lista
        ingredientes.add(new Ingrediente(fruta.getNombre(), gramosFruta, "g"));

        // 2) Cada ingrediente base se ajusta con regla de tres.
        //    Se redondea hacia arriba (Math.ceil) para no quedarse corto.
        for (Ingrediente base : getIngredientesBase()) {
            int cantidad = (int) Math.ceil(base.getCantidad() * gramosFruta / 1000.0);
            ingredientes.add(new Ingrediente(base.getNombre(), cantidad, base.getUnidad()));
        }

        // 3) ¿Cuántas porciones salen?  producto total / tamaño de una porción
        double productoTotal = rendimientoPorKilo * gramosFruta / 1000.0;
        double porciones = productoTotal / tamanoPorcion;

        return new ResultadoReceta(this, fruta, gramosFruta, ingredientes, porciones, precioPorKilo);
    }

    // ---------- Flujo 2: "Quiero una receta" (el usuario da las porciones) ----------

    public ResultadoReceta calcularPorPorciones(Fruta fruta, int porciones, double precioPorKilo) {
        // Producto que se necesita. Ej: 4 frascos x 250 g = 1000 g de mermelada
        int productoNecesario = porciones * tamanoPorcion;

        // Regla de tres: si 1000 g de fruta dan "rendimientoPorKilo",
        // ¿cuánta fruta hace falta para "productoNecesario"?
        int gramosFruta = (int) Math.ceil(productoNecesario * 1000.0 / rendimientoPorKilo);

        // Ya sabemos los gramos: reutilizamos el flujo 1
        return calcularPorGramos(fruta, gramosFruta, precioPorKilo);
    }

    /** ¿Esta receta se puede hacer con esa fruta? Se busca en el arreglo. */
    public boolean esCompatibleCon(Fruta fruta) {
        for (int i = 0; i < frutasCompatibles.length; i++) {
            if (frutasCompatibles[i] == fruta) {
                return true;
            }
        }
        return false;
    }

    // ---------- Getters ----------

    public String getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public String getIcono() {
        return icono;
    }

    public int getRendimientoPorKilo() {
        return rendimientoPorKilo;
    }

    public int getTamanoPorcion() {
        return tamanoPorcion;
    }

    public String getUnidadPorcion() {
        return unidadPorcion;
    }

    public String getNombrePorcion() {
        return nombrePorcion;
    }

    public Fruta[] getFrutasCompatibles() {
        return frutasCompatibles;
    }
}
