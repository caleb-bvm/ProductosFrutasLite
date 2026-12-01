<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<c:set var="titulo" value="Elige una receta"/>
<%@ include file="/WEB-INF/vistas/comun/cabecera.jspf" %>

<ol class="pasos" aria-label="Progreso">
    <li class="activo" aria-current="step"><span class="num">1</span><span class="etq">Receta</span></li>
    <li><span class="num">2</span><span class="etq">Fruta y porciones</span></li>
    <li><span class="num">3</span><span class="etq">Receta completa</span></li>
</ol>

<h1 class="headline">¿Qué quieres preparar?</h1>
<p class="subtitulo">Debajo de cada receta ves las frutas con las que se puede hacer.</p>

<c:if test="${not empty error}">
    <div class="alerta" role="alert"><span class="material-symbols-rounded">error</span>${error}</div>
</c:if>

<%-- Cada receta es un enlace al paso 2 --%>
<div class="grid">
    <c:forEach var="r" items="${recetas}">
        <a class="card" href="por-receta?receta=${r.id}">
            <span class="icono-receta"><span class="material-symbols-rounded">${r.icono}</span></span>
            <span>
                <span class="nombre">${r.nombre}</span><br>
                <%-- Mini avatares de las frutas compatibles --%>
                <c:forEach var="f" items="${r.frutasCompatibles}">
                    <span class="avatar avatar-mini" style="--c:${f.color}"
                          title="${f.nombre}"><img src="${pageContext.request.contextPath}/${f.imagen}" alt=""></span>
                </c:forEach>
            </span>
        </a>
    </c:forEach>
</div>

<div class="acciones">
    <a class="boton boton-texto" href="${pageContext.request.contextPath}/">
        <span class="material-symbols-rounded">arrow_back</span> Inicio
    </a>
</div>

<%@ include file="/WEB-INF/vistas/comun/pie.jspf" %>
