# Guía para defender el proyecto "Recetas con Fruta"

## 1. ¿Qué hace el programa? (explicarlo en 30 segundos)

Es una aplicación web que calcula recetas con fruta. Tiene dos caminos:

1. **"Tengo fruta"**: eliges una fruta, escribes cuántos gramos tienes y eliges una receta.
   El programa te dice qué otros ingredientes necesitas y cuántas porciones salen.
2. **"Quiero una receta"**: eliges la receta, la fruta y cuántas porciones quieres.
   El programa te dice cuánta fruta y cuántos ingredientes necesitas.

Si escribes el **precio por kg** (es opcional), también calcula cuánto cuesta.

## 2. Tecnologías

| Parte | Tecnología | Para qué |
|---|---|---|
| Front end | **JSP** (HTML + etiquetas `<c:...>`) | Las páginas que ve el usuario |
| Front end | **CSS** (`css/estilos.css`) | Colores, tamaños, tarjetas |
| Front end | **JavaScript** (`js/app.js`) | Sonidos, Enter para enviar, imagen que cambia |
| Back end | **Java + Servlets** | Recibe los formularios, valida y calcula |
| Servidor | **Tomcat** | Ejecuta la aplicación |

Patrón **MVC**:
- **Modelo** (`modelo/`): las clases con los datos y los cálculos.
- **Vista** (`WEB-INF/vistas/*.jsp`): las páginas.
- **Controlador** (`controlador/`): los Servlets que conectan todo.

---

## PARTE 1: FRONT END

### Páginas

| Archivo | Qué muestra |
|---|---|
| `index.jsp` | Bienvenida: pide el nombre. Después muestra los dos caminos |
| `porFruta-paso1.jsp` | Tarjetas con las 7 frutas |
| `porFruta-paso2.jsp` | Formulario: gramos, precio y receta |
| `porReceta-paso1.jsp` | Tarjetas con las 9 recetas |
| `porReceta-paso2.jsp` | Formulario: fruta, porciones y precio |
| `resultado.jsp` | Lista de ingredientes, porciones y costos (la usan los dos caminos) |
| `comun/cabecera.jspf` | Barra de arriba (logo y nombre). Se incluye en todas las páginas |
| `comun/pie.jspf` | Pie de página, sonidos y el JavaScript |
| `comun/campoPrecio.jspf` | El campo del precio (se repite en dos formularios, por eso está aparte) |

### Cosas que te pueden preguntar del front end

- **¿Qué es `${fruta.nombre}`?** Es *Expression Language*. Llama a `fruta.getNombre()` en Java y pone el resultado en la página.
- **¿Qué es `<c:forEach>`?** Un ciclo: repite el HTML por cada fruta o receta de la lista.
- **¿Qué es `<c:if>` / `<c:choose>`?** Condiciones, como un `if` / `if-else` en la página.
- **¿Qué es `<%@ include %>`?** Pega otro archivo (cabecera, pie). Así no se repite el mismo código en cada página.
- **¿Por qué las páginas están dentro de `WEB-INF`?** Para que el usuario no pueda abrirlas directamente. Solo se llega a ellas pasando por un Servlet.
- **Imagen FIJA**: el logo y la portada (`img/logo.svg`, `img/portada.svg`) siempre son las mismas.
- **Imagen DINÁMICA**: la imagen de la fruta cambia según la fruta elegida (`fruta.getImagen()` arma la ruta `img/frutas/mango.svg`).
  En el paso 2 de "Quiero una receta", JavaScript cambia la imagen en cuanto haces clic en otra fruta.
- **Audio** (`js/app.js`): suena un sonido de error si aparece un mensaje de error, uno de éxito al mostrar el resultado y un clic al elegir una opción.
- **Enter** (`js/app.js`): al presionar Enter en cualquier campo se envía el formulario.

---

## PARTE 2: BACK END

### Clases (cada una en una frase)

| Clase | Qué hace |
|---|---|
| `Fruta` | Guarda id, nombre y color de una fruta |
| `Ingrediente` | Guarda nombre, cantidad y unidad. Ej: "Azúcar, 600, g" |
| `Receta` (abstracta) | Clase **padre**. Tiene los datos de la receta y los **cálculos** |
| `Mermelada`, `Jugo`, ... (9 clases) | Clases **hijas**. Cada una solo dice sus ingredientes |
| `ResultadoReceta` | Lo que se muestra al final: ingredientes, porciones y costos |
| `Catalogo` | "Base de datos" en memoria: arreglos con todas las frutas y recetas |
| `Validador` | Revisa lo que escribió el usuario |
| `ValidacionException` | Error propio que lleva el mensaje para el usuario |
| `BienvenidaServlet` | Guarda el nombre del usuario en la sesión |
| `PorFrutaServlet` | Controla el camino "Tengo fruta" |
| `PorRecetaServlet` | Controla el camino "Quiero una receta" |

### Recorrido de una petición (ej: "Tengo fruta")

1. El usuario envía el formulario → llega a `PorFrutaServlet.doPost()`.
2. El Servlet usa `Validador` para revisar fruta, gramos, receta y precio.
   - Si algo está mal → se lanza `ValidacionException` → el `catch` vuelve a mostrar el formulario con el mensaje.
3. Si todo está bien → `receta.calcularPorGramos(fruta, gramos, precio)`.
4. El resultado se guarda con `request.setAttribute("resultado", ...)` y se envía a `resultado.jsp`.

### El cálculo: regla de tres

Cada receta tiene sus ingredientes **para 1000 g (1 kg) de fruta**.

**Camino 1 (tengo X gramos):**
```
cantidad = cantidad_para_1kg × gramos / 1000
```
Ejemplo: Compota con 700 g de mango. 1 kg lleva 150 g de azúcar, entonces
150 × 700 / 1000 = **105 g de azúcar**.

Porciones: 1 kg de fruta rinde 1000 g de compota, entonces con 700 g salen 700 g de compota.
700 / 125 (tamaño del pote) = **5.60 potes**.

**Camino 2 (quiero N porciones):**
```
producto necesario = porciones × tamaño de porción
gramos de fruta    = producto necesario × 1000 / rendimiento por kg
```
Ejemplo: 4 frascos de mermelada de 250 g = 1000 g de mermelada.
1 kg de fruta rinde 1100 g, entonces 1000 × 1000 / 1100 = 909.09 → **910 g de fruta**.
Con esos gramos se reutiliza el camino 1.

Se usa `Math.ceil` (redondear **hacia arriba**) para que nunca falte ingrediente.

**Costo:**
```
costo de la fruta  = precio por kg × gramos / 1000
costo por porción  = costo de la fruta / porciones
```

### Conceptos de POO en el proyecto

- **Clase y objeto**: `Fruta` es la clase; `new Fruta("mango", "Mango", "#FB8C00")` crea un objeto.
- **Encapsulamiento**: los atributos son `private` y se leen con *getters* (`getNombre()`).
- **Herencia**: `Mermelada extends Receta`. Mermelada recibe todos los atributos y métodos de Receta.
- **Clase abstracta**: `Receta` es `abstract`, no se puede hacer `new Receta(...)`. Solo se crean sus hijas.
- **Polimorfismo**: `Receta` declara `getIngredientesBase()` sin código, y cada hija lo escribe a su manera (`@Override`).
  El método `calcularPorGramos()` llama a `getIngredientesBase()` sin saber si es Mermelada o Jugo: Java usa la versión correcta.
- **Constructor y `super(...)`**: el constructor de `Mermelada` llama al de `Receta` con `super(...)` para darle sus datos.
- **Excepción propia**: `ValidacionException extends Exception`. Se lanza con `throw` y se atrapa con `try/catch`.
- **Arreglos**: `Catalogo` guarda las frutas en `Fruta[]` y las recetas en `Receta[]`. Se recorren con `for` para buscar.
- **`static`**: `Catalogo` y `Validador` tienen todo `static` porque hay un solo catálogo y no hace falta crear objetos.
- **Lista (`ArrayList`)**: los ingredientes del resultado se guardan en una lista porque la cantidad cambia según la receta.

### Validaciones (`Validador`)

| Dato | Regla |
|---|---|
| Nombre (**texto**) | No vacío, solo letras y espacios, de 2 a 40 letras |
| Gramos | Número entero entre 50 y 20000 |
| Porciones | Número entero entre 1 y 100 |
| Precio (**punto decimal**) | Opcional. No acepta coma. Máximo dos decimales. Mayor que 0 y hasta 1000 |
| Fruta y receta | Deben existir en el catálogo y ser compatibles |

- **¿Qué es `matches("[A-Za-z...]+")`?** Revisa que el texto tenga solo esos caracteres (expresión regular).
- **¿Por qué `try/catch` con `Integer.parseInt`?** Si el texto no es un número, `parseInt` lanza un error. Lo atrapamos y mostramos un mensaje claro.
- **Dos decimales**: `ResultadoReceta.dosDecimales()` usa `String.format(Locale.US, "%.2f", numero)`. `%.2f` significa "dos decimales" y `Locale.US` hace que salga con punto (2.50).

### Preguntas típicas del profesor

- **¿Dónde se guardan los datos?** En memoria, en los arreglos de `Catalogo`. No hay base de datos.
- **¿Cómo recuerda mi nombre en todas las páginas?** Con la **sesión**: `request.getSession().setAttribute("nombreUsuario", nombre)`.
- **¿Diferencia entre GET y POST?** GET muestra páginas (ej: la lista de frutas). POST envía el formulario para calcular.
- **¿Cómo agrego una receta nueva?** Creo una clase hija de `Receta` con sus ingredientes y la agrego al arreglo `RECETAS` del `Catalogo`.
- **¿Cómo agrego una fruta?** Creo el objeto en `Catalogo`, la agrego al arreglo `FRUTAS` y pongo su imagen en `img/frutas/`.
- **¿Por qué el resultado usa la misma página para los dos caminos?** Para no repetir código; `porcionesPedidas` indica de qué camino viene.
