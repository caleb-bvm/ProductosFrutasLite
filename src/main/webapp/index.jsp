<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<c:set var="titulo" value="Inicio"/>
<%@ include file="/WEB-INF/vistas/comun/cabecera.jspf" %>

<c:choose>
    <%-- Todavía no sabemos el nombre: mostramos el formulario de bienvenida --%>
    <c:when test="${empty sessionScope.nombreUsuario}">
        <section class="hero hero-bienvenida">
            <%-- Imagen FIJA: siempre es la misma --%>
            <img class="portada" src="${pageContext.request.contextPath}/img/portada.svg"
                 alt="Canasta con frutas" width="220" height="160">
            <h1 class="headline">¡Bienvenido!</h1>
            <p class="subtitulo">Antes de empezar, dinos cómo te llamas.</p>
        </section>

        <c:if test="${not empty error}">
            <div class="alerta" role="alert"><span class="material-symbols-rounded">error</span>${error}</div>
        </c:if>

        <form method="post" action="bienvenida" class="form-bienvenida">
            <div class="campo">
                <label for="nombre">Tu nombre</label>
                <div class="caja">
                    <input type="text" id="nombre" name="nombre" autocomplete="given-name" autofocus
                           maxlength="40" value="<c:out value='${param.nombre}'/>" placeholder="Ej: María">
                </div>
                <span class="ayuda">Solo letras y espacios. Presiona Enter para continuar.</span>
            </div>
            <div class="acciones">
                <button type="submit" class="boton boton-relleno">
                    Continuar <span class="material-symbols-rounded">arrow_forward</span>
                </button>
            </div>
        </form>
    </c:when>

    <%-- Ya sabemos el nombre: mostramos los dos flujos --%>
    <c:otherwise>
        <section class="hero">
            <h1 class="headline">Hola, <c:out value="${sessionScope.nombreUsuario}"/>. ¿Qué quieres preparar hoy?</h1>
            <p class="subtitulo">
                Elige cómo empezar: por la fruta que tienes o por la receta que quieres.
                <a class="enlace" href="bienvenida">Cambiar nombre</a>
            </p>
        </section>

        <div class="grid grid-inicio">
            <%-- Flujo 1: empiezo por la fruta --%>
            <a class="card card-grande card-primaria" href="por-fruta">
                <span class="icono-grande"><span class="material-symbols-rounded">scale</span></span>
                <h2>Tengo fruta</h2>
                <p>Dime qué fruta y cuántos gramos tienes, elige una receta y te digo qué más necesitas.</p>
                <span class="boton boton-relleno">
                    Empezar <span class="material-symbols-rounded">arrow_forward</span>
                </span>
            </a>

            <%-- Flujo 2: empiezo por la receta --%>
            <a class="card card-grande card-terciaria" href="por-receta">
                <span class="icono-grande"><span class="material-symbols-rounded">menu_book</span></span>
                <h2>Quiero una receta</h2>
                <p>Elige la receta, la fruta y cuántas porciones quieres, y te doy todos los ingredientes.</p>
                <span class="boton boton-relleno">
                    Empezar <span class="material-symbols-rounded">arrow_forward</span>
                </span>
            </a>
        </div>
    </c:otherwise>
</c:choose>

<%@ include file="/WEB-INF/vistas/comun/pie.jspf" %>
