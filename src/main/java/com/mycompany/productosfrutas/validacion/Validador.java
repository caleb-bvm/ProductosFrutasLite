package com.mycompany.productosfrutas.validacion;

import com.mycompany.productosfrutas.datos.Catalogo;
import com.mycompany.productosfrutas.modelo.Fruta;
import com.mycompany.productosfrutas.modelo.Receta;

/**
 * Revisa los datos que escribe el usuario en los formularios.
 * Si algo está mal, lanza una ValidacionException con un mensaje que se muestra en pantalla.
 */
public class Validador {

    // Límites permitidos (las páginas también los muestran como ayuda)
    public static final int GRAMOS_MIN = 50;
    public static final int GRAMOS_MAX = 20000;
    public static final int PORCIONES_MIN = 1;
    public static final int PORCIONES_MAX = 100;

    // ---------- Validación de TEXTO: el nombre ----------

    public static String validarNombre(String nombre) throws ValidacionException {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new ValidacionException("Escribe tu nombre.");
        }
        nombre = nombre.trim();
        // Solo letras (con tildes y ñ) y espacios
        if (!nombre.matches("[A-Za-zÁÉÍÓÚáéíóúÜüÑñ ]+")) {
            throw new ValidacionException("El nombre solo puede tener letras y espacios (sin números ni símbolos).");
        }
        if (nombre.length() < 2 || nombre.length() > 40) {
            throw new ValidacionException("El nombre debe tener entre 2 y 40 letras.");
        }
        return nombre;
    }

    // ---------- Validación de NÚMEROS ENTEROS: gramos y porciones ----------

    public static int validarGramos(String texto) throws ValidacionException {
        int gramos;
        try {
            gramos = Integer.parseInt(texto.trim());
        } catch (Exception e) {
            // Entra aquí si está vacío o si no es un número entero
            throw new ValidacionException("Escribe los gramos como un número entero (ej: 500).");
        }
        if (gramos < GRAMOS_MIN || gramos > GRAMOS_MAX) {
            throw new ValidacionException("La cantidad de fruta debe estar entre "
                    + GRAMOS_MIN + " g y " + GRAMOS_MAX + " g.");
        }
        return gramos;
    }

    public static int validarPorciones(String texto) throws ValidacionException {
        int porciones;
        try {
            porciones = Integer.parseInt(texto.trim());
        } catch (Exception e) {
            throw new ValidacionException("Escribe las porciones como un número entero (ej: 4).");
        }
        if (porciones < PORCIONES_MIN || porciones > PORCIONES_MAX) {
            throw new ValidacionException("Las porciones deben estar entre "
                    + PORCIONES_MIN + " y " + PORCIONES_MAX + ".");
        }
        return porciones;
    }

    // ---------- Validación de PUNTO DECIMAL: el precio (opcional) ----------

    public static double validarPrecio(String precio) throws ValidacionException {
        // Si lo deja vacío, no se calcula el costo (devolvemos 0)
        if (precio == null || precio.trim().isEmpty()) {
            return 0;
        }
        precio = precio.trim();
        if (precio.contains(",")) {
            throw new ValidacionException("Usa punto (.) para los decimales del precio, no coma. Ej: 2.50");
        }
        // Números, y si hay punto, máximo dos decimales. Ej: "2", "2.5", "2.50"
        if (!precio.matches("[0-9]+(\\.[0-9]{1,2})?")) {
            throw new ValidacionException("El precio debe ser un número con punto decimal y máximo dos decimales. Ej: 2.50");
        }
        double valor = Double.parseDouble(precio);
        if (valor <= 0 || valor > 1000) {
            throw new ValidacionException("El precio por kg debe ser mayor que 0 y máximo 1000.");
        }
        return valor;
    }

    // ---------- Validación de lo que el usuario ELIGE: fruta y receta ----------

    public static Fruta validarFruta(String id) throws ValidacionException {
        Fruta fruta = Catalogo.buscarFruta(id);
        if (fruta == null) {
            throw new ValidacionException("Selecciona una fruta.");
        }
        return fruta;
    }

    public static Receta validarReceta(String id) throws ValidacionException {
        Receta receta = Catalogo.buscarReceta(id);
        if (receta == null) {
            throw new ValidacionException("Selecciona una receta.");
        }
        return receta;
    }

    public static void validarCompatibilidad(Receta receta, Fruta fruta) throws ValidacionException {
        if (!receta.esCompatibleCon(fruta)) {
            throw new ValidacionException("La receta " + receta.getNombre()
                    + " no se puede preparar con " + fruta.getNombre() + ".");
        }
    }
}
