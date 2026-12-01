package com.mycompany.productosfrutas.modelo;

/**
 * Un ingrediente con su cantidad y unidad.
 * Ejemplo: "Azúcar", 600, "g"
 */
public class Ingrediente {

    private String nombre;
    private int cantidad;
    private String unidad;  // "g", "ml" o "unid."

    public Ingrediente(String nombre, int cantidad, String unidad) {
        this.nombre = nombre;
        this.cantidad = cantidad;
        this.unidad = unidad;
    }

    public String getNombre() {
        return nombre;
    }

    public int getCantidad() {
        return cantidad;
    }

    public String getUnidad() {
        return unidad;
    }
}
