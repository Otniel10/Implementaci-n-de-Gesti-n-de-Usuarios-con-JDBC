<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fn" uri="jakarta.tags.functions" %>
<c:if test="${requestScope.personas == null}"><c:redirect url="/listar"/></c:if>
<c:set var="titulo" value="Mis contactos"/>
<c:set var="listado" value="${true}"/>
<%@ include file="WEB-INF/cabecera.jspf" %>
<main class="ancho">
    <section class="portada" aria-labelledby="titulo">
        <div class="buscador">
            <p class="sobrelinea">Directorio</p>
            <h1 id="titulo">Mis contactos <span class="contador">${fn:length(personas)}</span></h1>
            <label class="buscar">
                <svg aria-hidden="true"><use href="assets/iconos.svg#buscar"/></svg>
                <input id="buscar" type="search" autocomplete="off" aria-label="Buscar por nombre, apellido, cédula o ID"
                       placeholder="Buscar por nombre, cédula o ID">
            </label>
        </div>
        <img src="assets/directorio.svg" alt="" width="340" height="190">
    </section>
    <div class="panel directorio">
        <table aria-label="Contactos">
            <thead>
            <tr>
                <th scope="col" aria-sort="ascending"><button type="button" data-campo="id">ID<svg aria-hidden="true"><use href="assets/iconos.svg#orden"/></svg></button></th>
                <th scope="col"><button type="button" data-campo="nombre">Nombre y apellido<svg aria-hidden="true"><use href="assets/iconos.svg#orden"/></svg></button></th>
                <th scope="col"><button type="button" data-campo="cedula">Cédula<svg aria-hidden="true"><use href="assets/iconos.svg#orden"/></svg></button></th>
                <th scope="col" class="acciones">Acciones</th>
            </tr>
            </thead>
            <tbody id="contactos">
            <c:forEach items="${personas}" var="p">
                <tr>
                    <td class="id">${p.id}</td>
                    <td class="nombre">
                        <div class="identidad">
                            <span class="avatar tono-${(p.id - 1) mod 5}" aria-hidden="true"><c:out value="${fn:substring(p.nombre, 0, 1)}${fn:substring(p.apellido, 0, 1)}"/></span>
                            <span><c:out value="${p.nombre} ${p.apellido}"/></span>
                        </div>
                    </td>
                    <td class="cedula"><c:out value="${p.cedula}"/></td>
                    <td class="acciones">
                        <div class="fila">
                            <a class="editar" href="ActualizarPersona?id=${p.id}" aria-label="Editar a ${fn:escapeXml(p.nombre)} ${fn:escapeXml(p.apellido)}">
                                <svg aria-hidden="true"><use href="assets/iconos.svg#editar"/></svg>Editar
                            </a>
                            <a class="eliminar" href="EliminarPersona?id=${p.id}" aria-label="Eliminar a ${fn:escapeXml(p.nombre)} ${fn:escapeXml(p.apellido)}">
                                <svg aria-hidden="true"><use href="assets/iconos.svg#eliminar"/></svg>Eliminar
                            </a>
                        </div>
                    </td>
                </tr>
            </c:forEach>
            </tbody>
        </table>
        <div class="vacio" id="vacio" hidden>
            <c:choose>
                <c:when test="${empty personas}">
                    <h2>Tu agenda está vacía</h2>
                    <a href="registrar">Añadir el primer contacto</a>
                </c:when>
                <c:otherwise>
                    <h2>No se encontraron contactos</h2>
                    <button type="button" id="limpiar">Limpiar búsqueda</button>
                </c:otherwise>
            </c:choose>
        </div>
        <div class="pie fila">
            <span role="status" id="resumen"></span>
            <nav aria-label="Paginación" class="fila" hidden>
                <button type="button" id="anterior" aria-label="Página anterior"><svg aria-hidden="true"><use href="assets/iconos.svg#izquierda"/></svg></button>
                <span id="pagina" aria-current="page"></span>
                <button type="button" id="siguiente" aria-label="Página siguiente"><svg aria-hidden="true"><use href="assets/iconos.svg#derecha"/></svg></button>
            </nav>
        </div>
    </div>
</main>
</body>
</html>
