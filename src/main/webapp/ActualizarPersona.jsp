<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fn" uri="jakarta.tags.functions" %>
<c:if test="${empty persona}"><c:redirect url="/listar"/></c:if>
<c:set var="titulo" value="Editar contacto"/>
<c:set var="accion" value="ActualizarPersona"/>
<%@ include file="WEB-INF/formulario.jspf" %>
