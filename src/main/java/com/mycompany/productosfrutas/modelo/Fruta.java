package com.mycompany.productosfrutas.modelo;

/**
 * Una fruta del sistema (se asume que ya está pelada).
 * Solo guarda datos: id, nombre y color.
 */
public class Fruta {

    private String id;      // Se usa en los formularios (ej: "fresa")
    private String nombre;  // Lo que ve el usuario (ej: "Fresa")
    private String color;   // Color del círculo detrás de la imagen (ej: "#E53935")

    public Fruta(String id, String nombre, String color) {
        this.id = id;
        this.nombre = nombre;
        this.color = color;
    }

    public String getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getColor() {
        return color;
    }

    /**
     * Imagen DINÁMICA: la ruta depende de la fruta.
     * Ejemplo: la fruta "mango" usa la imagen "img/frutas/mango.svg".
     */
    public String getImagen() {
        return "img/frutas/" + id + ".svg";
    }
}
