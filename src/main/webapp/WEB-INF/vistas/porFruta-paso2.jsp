<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<c:set var="titulo" value="Gramos y receta"/>
<%@ include file="/WEB-INF/vistas/comun/cabecera.jspf" %>

<ol class="pasos" aria-label="Progreso">
    <li class="hecho"><span class="num"><span class="material-symbols-rounded">check</span></span><span class="etq">Fruta</span></li>
    <li class="activo" aria-current="step"><span class="num">2</span><span class="etq">Gramos y receta</span></li>
    <li><span class="num">3</span><span class="etq">Ingredientes</span></li>
</ol>

<div class="resultado-cabecera">
    <span class="avatar avatar-grande" style="--c:${fruta.color}"><img src="${pageContext.request.contextPath}/${fruta.imagen}" alt=""></span>
    <div>
        <h1 class="headline">${fruta.nombre}</h1>
        <span class="subtitulo">¿Cuánta fruta tienes y qué quieres preparar?</span>
    </div>
</div>

<c:if test="${not empty error}">
    <div class="alerta" role="alert"><span class="material-symbols-rounded">error</span>${error}</div>
</c:if>

<form method="post" action="por-fruta">
    <%-- La fruta elegida viaja oculta en el formulario --%>
    <input type="hidden" name="fruta" value="${fruta.id}">

    <%-- Campo: gramos de fruta (se conserva el valor si hubo error) --%>
    <div class="campo">
        <label for="gramos">Cantidad de fruta</label>
        <div class="caja">
            <input type="number" id="gramos" name="gramos" required inputmode="numeric"
                   min="${gramosMin}" max="${gramosMax}" step="1"
                   value="<c:out value='${param.gramos}'/>" placeholder="Ej: 500">
            <span class="sufijo">g</span>
        </div>
        <span class="ayuda">Entre ${gramosMin} g y ${gramosMax} g</span>
    </div>

    <%@ include file="/WEB-INF/vistas/comun/campoPrecio.jspf" %>

    <%-- Solo se muestran las recetas compatibles con la fruta --%>
    <h2 class="titulo-seccion">Elige una receta</h2>
    <div class="grid">
        <c:forEach var="r" items="${recetas}">
            <label class="card opcion">
                <input type="radio" name="receta" value="${r.id}" required
                       ${param.receta == r.id ? 'checked' : ''}>
                <span class="icono-receta"><span class="material-symbols-rounded">${r.icono}</span></span>
                <span>
                    <span class="nombre">${r.nombre}</span>
                    <span class="detalle">${r.descripcion}</span>
                </span>
            </label>
        </c:forEach>
    </div>

    <div class="acciones">
        <button type="submit" class="boton boton-relleno">
            <span class="material-symbols-rounded">calculate</span> Calcular ingredientes
        </button>
        <a class="boton boton-texto" href="por-fruta">
            <span class="material-symbols-rounded">arrow_back</span> Cambiar fruta
        </a>
    </div>
</form>

<%@ include file="/WEB-INF/vistas/comun/pie.jspf" %>
