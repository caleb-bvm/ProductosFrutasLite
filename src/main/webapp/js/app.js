/*
 * Comportamiento en el navegador:
 *  - Requisito 9  (Audio): sonidos de éxito, error y selección.
 *  - Requisito 11 (Ejecutar con Enter): Enter envía el formulario desde cualquier campo.
 *  - Requisito 6  (Imagen dinámica): la vista previa de la fruta cambia al elegir otra.
 */
document.addEventListener("DOMContentLoaded", function () {

    // ---------- Audio ----------
    function reproducir(id) {
        var audio = document.getElementById(id);
        if (!audio) {
            return;
        }
        audio.currentTime = 0;
        // El navegador puede bloquear el sonido si aún no hubo interacción; se ignora el error
        var promesa = audio.play();
        if (promesa) {
            promesa.catch(function () {});
        }
    }

    // Si la página muestra un error de validación, suena el sonido de error
    if (document.querySelector(".alerta[role=alert]")) {
        reproducir("sonidoError");
    }
    // Si la página muestra el resultado de la receta, suena el sonido de éxito
    if (document.querySelector(".resultado")) {
        reproducir("sonidoExito");
    }

    // ---------- Ejecutar con Enter ----------
    // En cualquier campo de un formulario (texto, número u opción), Enter lo envía.
    document.querySelectorAll("form").forEach(function (formulario) {
        formulario.addEventListener("keydown", function (evento) {
            var campo = evento.target;
            if (evento.key === "Enter" && campo.tagName === "INPUT") {
                evento.preventDefault();
                // Con Enter sobre una opción, primero se marca y luego se envía
                if (campo.type === "radio") {
                    campo.checked = true;
                }
                formulario.requestSubmit();
            }
        });
    });

    // ---------- Selección de opciones: sonido + imagen dinámica ----------
    var vistaPrevia = document.getElementById("vistaPrevia");
    var imagenFruta = document.getElementById("imagenFrutaElegida");

    function mostrarFruta(radio) {
        if (!vistaPrevia || !radio.dataset.imagen) {
            return;
        }
        imagenFruta.src = radio.dataset.imagen;
        imagenFruta.alt = radio.dataset.nombre;
        vistaPrevia.style.setProperty("--c", radio.dataset.color);
        vistaPrevia.hidden = false;
    }

    document.querySelectorAll("input[type=radio]").forEach(function (radio) {
        radio.addEventListener("change", function () {
            reproducir("sonidoClic");
            mostrarFruta(radio);
        });
        // Si la página se recargó con una fruta ya marcada (por un error), se muestra
        if (radio.checked) {
            mostrarFruta(radio);
        }
    });
});
