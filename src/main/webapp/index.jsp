<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<!DOCTYPE html>
<html>
<head>
<title>JSP - Hello World</title>
</head>
<body>
	<h1>Gestión de Usuarios - Listar</h1>


	<a href="${pageContext.request.contextPath}/registrar">Nueva
		Persona</a>

	<table>
		<thead>
			<tr>
				<td>Id</td>
				<td>Cédula</td>
				<td>Nombre</td>
				<td>Apellido</td>
				<td>Acciones</td>
			</tr>
		</thead>
		<tbody>

			<c:forEach items="${personas}" var="p">


				<tr>
					<td>${p.id}</td>
					<td>${p.cedula}</td>
					<td>${p.nombre}</td>
					<td>${p.apellido}</td>
					<td><a href="ActualizarPersona?id=${p.id}">Editar</a> | <a
						href="EliminarPersona?id=${p.id}">Eliminar</a></td>
				</tr>

			</c:forEach>

		</tbody>
	</table>
</body>
</html>