<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<c:if test="${empty persona}"><c:redirect url="/listar"/></c:if>
<c:set var="titulo" value="Eliminar contacto"/>
<%@ include file="WEB-INF/cabecera.jspf" %>
<main class="ficha">
    <a class="volver" href="listar"><svg aria-hidden="true"><use href="assets/iconos.svg#volver"/></svg>Volver a contactos</a>
    <form class="panel contenido" action="EliminarPersona" method="post">
        <div class="fila encabezado">
            <span class="simbolo alerta"><svg aria-hidden="true"><use href="assets/iconos.svg#eliminar"/></svg></span>
            <div>
                <p class="sobrelinea">Confirmación</p>
                <h1>¿Eliminar contacto?</h1>
                <p>Esta acción no se puede deshacer.</p>
            </div>
        </div>
        <div class="datos">
            <h2><c:out value="${persona.nombre} ${persona.apellido}"/></h2>
            <p>Cédula <strong><c:out value="${persona.cedula}"/></strong> · ID ${persona.id}</p>
        </div>
        <input type="hidden" name="id" value="${persona.id}">
        <div class="fila controles">
            <a class="boton" href="listar">Cancelar</a>
            <button class="boton peligro" type="submit">Eliminar contacto</button>
        </div>
    </form>
</main>
</body>
</html>
