<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<c:set var="titulo" value="Ingredientes"/>
<%-- Atajos para no repetir "resultado." en toda la página --%>
<c:set var="receta" value="${resultado.receta}"/>
<c:set var="fruta" value="${resultado.fruta}"/>
<%@ include file="/WEB-INF/vistas/comun/cabecera.jspf" %>

<%-- Esta vista la usan los dos flujos; "porcionesPedidas" solo existe en el flujo 2 --%>
<ol class="pasos" aria-label="Progreso">
    <c:choose>
        <c:when test="${empty porcionesPedidas}">
            <li class="hecho"><span class="num"><span class="material-symbols-rounded">check</span></span><span class="etq">Fruta</span></li>
            <li class="hecho"><span class="num"><span class="material-symbols-rounded">check</span></span><span class="etq">Gramos y receta</span></li>
            <li class="activo" aria-current="step"><span class="num">3</span><span class="etq">Ingredientes</span></li>
        </c:when>
        <c:otherwise>
            <li class="hecho"><span class="num"><span class="material-symbols-rounded">check</span></span><span class="etq">Receta</span></li>
            <li class="hecho"><span class="num"><span class="material-symbols-rounded">check</span></span><span class="etq">Fruta y porciones</span></li>
            <li class="activo" aria-current="step"><span class="num">3</span><span class="etq">Receta completa</span></li>
        </c:otherwise>
    </c:choose>
</ol>

<section class="resultado">
    <div class="resultado-cabecera">
        <span class="icono-receta icono-grande"><span class="material-symbols-rounded">${receta.icono}</span></span>
        <%-- Imagen DINÁMICA: depende de la fruta elegida --%>
        <span class="avatar avatar-grande" style="--c:${fruta.color}">
            <img src="${pageContext.request.contextPath}/${fruta.imagen}" alt="${fruta.nombre}">
        </span>
        <div>
            <h2>${receta.nombre} de ${fruta.nombre}</h2>
            <span class="detalle">
                <c:choose>
                    <c:when test="${empty porcionesPedidas}">
                        Con ${resultado.gramosFruta} g de fruta
                    </c:when>
                    <c:otherwise>
                        Para ${porcionesPedidas} ${receta.nombrePorcion} de
                        ${receta.tamanoPorcion}
                        ${receta.unidadPorcion}
                    </c:otherwise>
                </c:choose>
            </span>
        </div>
    </div>

    <%-- Lista de ingredientes. El primero (status.first) siempre es la fruta. --%>
    <ul class="lista-ingredientes">
        <c:forEach var="ing" items="${resultado.ingredientes}" varStatus="status">
            <li class="${status.first ? 'principal' : ''}">
                <span>${ing.nombre}</span>
                <span class="cantidad">
                    ${ing.cantidad} ${ing.unidad}
                </span>
            </li>
        </c:forEach>
    </ul>

    <span class="chip">
        <span class="material-symbols-rounded">restaurant</span>
        <%-- Formato a dos decimales (requisito 12): ver ResultadoReceta.dosDecimales() --%>
        Rinde aprox. ${resultado.porcionesTexto}
        ${receta.nombrePorcion} de
        ${receta.tamanoPorcion} ${receta.unidadPorcion}
    </span>

    <%-- Costo: solo si el usuario escribió el precio por kg --%>
    <c:if test="${resultado.tieneCosto}">
        <ul class="lista-ingredientes lista-costos">
            <li>
                <span>Precio de la fruta por kg</span>
                <span class="cantidad">&#36;${resultado.precioPorKiloTexto}</span>
            </li>
            <li class="principal">
                <span>Costo de la fruta</span>
                <span class="cantidad">&#36;${resultado.costoFrutaTexto}</span>
            </li>
            <li>
                <span>Costo por porción</span>
                <span class="cantidad">&#36;${resultado.costoPorPorcionTexto}</span>
            </li>
        </ul>
    </c:if>
</section>

<%-- Aviso si la fruta no alcanza ni para una porción completa --%>
<c:if test="${resultado.porciones < 1}">
    <div class="alerta aviso" role="status" style="margin-top:20px">
        <span class="material-symbols-rounded">info</span>
        Con esta cantidad de fruta no alcanza para una porción completa.
    </div>
</c:if>

<div class="acciones">
    <a class="boton boton-relleno" href="${urlVolver}">
        <span class="material-symbols-rounded">refresh</span> Calcular otra vez
    </a>
    <a class="boton boton-texto" href="${pageContext.request.contextPath}/">
        <span class="material-symbols-rounded">home</span> Inicio
    </a>
</div>

<%@ include file="/WEB-INF/vistas/comun/pie.jspf" %>
