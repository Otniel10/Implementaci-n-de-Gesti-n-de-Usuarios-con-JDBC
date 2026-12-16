<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ taglib prefix="fn" uri="jakarta.tags.functions"%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Actualizar Persona</title>
</head>
<body>

    <h1>Gestión de Usuarios - Actualizar</h1>

    <form action="ActualizarPersona" method="post">

        <label for="id">Id:</label>
        <input type="text" id="id" name="id"
               value="${persona.id}" readonly>
        <br><br>

        <label for="cedula">Cédula:</label>
        <input type="text" id="cedula" name="cedula"
               value="${fn:escapeXml(persona.cedula)}" maxlength="20" required>
        <br><br>

        <label for="nombre">Nombre:</label>
        <input type="text" id="nombre" name="nombre"
               value="${fn:escapeXml(persona.nombre)}" maxlength="100" required>
        <br><br>

        <label for="apellido">Apellido:</label>
        <input type="text" id="apellido" name="apellido"
               value="${fn:escapeXml(persona.apellido)}" maxlength="100" required>
        <br><br>

        <input type="submit" value="Actualizar">

        <a href="listar">Cancelar</a>

    </form>

</body>
</html>