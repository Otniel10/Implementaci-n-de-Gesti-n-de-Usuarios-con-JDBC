<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ taglib prefix="c" uri="jakarta.tags.core"%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Eliminar Persona</title>
</head>
<body>

    <h1>Gestión de Usuarios - Eliminar</h1>

    <p>¿Está seguro de eliminar a la siguiente persona?</p>

    <p>Id: ${persona.id}</p>
    <p>Cédula: <c:out value="${persona.cedula}"/></p>
    <p>Nombre: <c:out value="${persona.nombre}"/></p>
    <p>Apellido: <c:out value="${persona.apellido}"/></p>

    <form action="EliminarPersona" method="post">

        <input type="hidden" name="id" value="${persona.id}">

        <input type="submit" value="Confirmar eliminación">

        <a href="listar">Cancelar</a>

    </form>

</body>
</html>