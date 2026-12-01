<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<c:set var="titulo" value="Elige una fruta"/>
<%@ include file="/WEB-INF/vistas/comun/cabecera.jspf" %>

<ol class="pasos" aria-label="Progreso">
    <li class="activo" aria-current="step"><span class="num">1</span><span class="etq">Fruta</span></li>
    <li><span class="num">2</span><span class="etq">Gramos y receta</span></li>
    <li><span class="num">3</span><span class="etq">Ingredientes</span></li>
</ol>

<h1 class="headline">¿Qué fruta tienes?</h1>
<p class="subtitulo">Considera la fruta ya pelada.</p>

<c:if test="${not empty error}">
    <div class="alerta" role="alert"><span class="material-symbols-rounded">error</span>${error}</div>
</c:if>

<%-- Cada fruta es un enlace al paso 2 --%>
<div class="grid">
    <c:forEach var="f" items="${frutas}">
        <a class="card" href="por-fruta?fruta=${f.id}">
            <span class="avatar" style="--c:${f.color}"><img src="${pageContext.request.contextPath}/${f.imagen}" alt=""></span>
            <span class="nombre">${f.nombre}</span>
        </a>
    </c:forEach>
</div>

<div class="acciones">
    <a class="boton boton-texto" href="${pageContext.request.contextPath}/">
        <span class="material-symbols-rounded">arrow_back</span> Inicio
    </a>
</div>

<%@ include file="/WEB-INF/vistas/comun/pie.jspf" %>
