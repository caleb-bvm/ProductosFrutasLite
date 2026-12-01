<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<c:set var="titulo" value="Fruta y porciones"/>
<%@ include file="/WEB-INF/vistas/comun/cabecera.jspf" %>

<ol class="pasos" aria-label="Progreso">
    <li class="hecho"><span class="num"><span class="material-symbols-rounded">check</span></span><span class="etq">Receta</span></li>
    <li class="activo" aria-current="step"><span class="num">2</span><span class="etq">Fruta y porciones</span></li>
    <li><span class="num">3</span><span class="etq">Receta completa</span></li>
</ol>

<div class="resultado-cabecera">
    <span class="icono-receta icono-grande"><span class="material-symbols-rounded">${receta.icono}</span></span>
    <div>
        <h1 class="headline">${receta.nombre}</h1>
        <span class="subtitulo">${receta.descripcion}</span>
    </div>
    <%-- Imagen DINÁMICA: cambia en pantalla cada vez que eliges otra fruta (ver js/app.js) --%>
    <span class="avatar avatar-grande vista-previa" id="vistaPrevia" hidden>
        <img id="imagenFrutaElegida" src="" alt="">
    </span>
</div>

<c:if test="${not empty error}">
    <div class="alerta" role="alert"><span class="material-symbols-rounded">error</span>${error}</div>
</c:if>

<form method="post" action="por-receta">
    <%-- La receta elegida viaja oculta en el formulario --%>
    <input type="hidden" name="receta" value="${receta.id}">

    <%-- Solo se muestran las frutas compatibles con la receta --%>
    <h2 class="titulo-seccion">Elige la fruta</h2>
    <div class="grid">
        <c:forEach var="f" items="${receta.frutasCompatibles}">
            <label class="card opcion">
                <input type="radio" name="fruta" value="${f.id}" required
                       data-imagen="${pageContext.request.contextPath}/${f.imagen}"
                       data-nombre="${f.nombre}" data-color="${f.color}"
                       ${param.fruta == f.id ? 'checked' : ''}>
                <span class="avatar" style="--c:${f.color}"><img src="${pageContext.request.contextPath}/${f.imagen}" alt=""></span>
                <span class="nombre">${f.nombre}</span>
            </label>
        </c:forEach>
    </div>

    <%-- Campo: número de porciones (se conserva el valor si hubo error) --%>
    <h2 class="titulo-seccion">¿Cuántas porciones?</h2>
    <div class="campo">
        <label for="porciones">Porciones</label>
        <div class="caja">
            <input type="number" id="porciones" name="porciones" required inputmode="numeric"
                   min="${porcionesMin}" max="${porcionesMax}" step="1"
                   value="<c:out value='${param.porciones}'/>" placeholder="Ej: 4">
            <span class="sufijo">${receta.nombrePorcion}</span>
        </div>
        <span class="ayuda">
            Cada porción: ${receta.tamanoPorcion}
            ${receta.unidadPorcion} · entre ${porcionesMin} y ${porcionesMax}
        </span>
    </div>

    <%@ include file="/WEB-INF/vistas/comun/campoPrecio.jspf" %>

    <div class="acciones">
        <button type="submit" class="boton boton-relleno">
            <span class="material-symbols-rounded">calculate</span> Ver receta completa
        </button>
        <a class="boton boton-texto" href="por-receta">
            <span class="material-symbols-rounded">arrow_back</span> Cambiar receta
        </a>
    </div>
</form>

<%@ include file="/WEB-INF/vistas/comun/pie.jspf" %>
