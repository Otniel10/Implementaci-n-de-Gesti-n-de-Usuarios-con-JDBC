<%--
  Created by IntelliJ IDEA.
  User: oscar
  Date: 15/12/26
  Time: 3:50 p. m.
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<html>
  <head>
    <title>Registrar Usuario</title>
  </head>
  <body>
        <h1>Registro</h1>
    <form method="POST" action="${pageContext.request.contextPath}/registrar"">


     	<label for="cedula">Cedula:</label>
     	<input type="text" id="cedula" name="cedula" value="${persona.cedula}" ><br><br>

     	<label for="nombre">Nombre:</label>
     	<input type="text" id="nombre" name="nombre" value="${persona.nombre}" ><br><br>

     	<label for="apellido">Apellido:</label>
     	<input type="text" id="apellido" name="apellido" value="${persona.apellido}" ><br><br>

     	<input type="submit" value="Guardar"/>


     </form>
  </body>
</html>
