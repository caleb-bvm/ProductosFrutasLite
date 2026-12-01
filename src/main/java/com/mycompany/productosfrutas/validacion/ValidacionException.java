package com.mycompany.productosfrutas.validacion;

/**
 * Excepción propia que se lanza cuando un dato ingresado por el usuario no es válido.
 * Su mensaje se muestra directamente en pantalla.
 */
public class ValidacionException extends Exception {

    public ValidacionException(String mensaje) {
        super(mensaje);
    }
}
