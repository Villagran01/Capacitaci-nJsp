<%--
  Created by IntelliJ IDEA.
  User: Ralen
  Date: 13-11-2025
  Time: 21:36
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Administración de Cursos</title>
</head>
<body>
<h2>Administración de Cursos</h2>

<p><a href="<c:url value='/admin/cursos/nuevo'/>">Nuevo curso</a></p>

<table border="1">
    <tr>
        <th>ID</th>
        <th>Nombre</th>
        <th>Instructor</th>
        <th>Cupos</th>
        <th>Acciones</th>
    </tr>
    <c:forEach var="c" items="${cursos}">
        <tr>
            <td>${c.id}</td>
            <td>${c.nombre}</td>
            <td><c:out value="${c.instructor != null ? c.instructor.nombre : 'Sin instructor'}"/></td>
            <td>${c.cupos}</td>
            <td>
                <a href="<c:url value='/admin/cursos/editar/${c.id}'/>">Editar</a>
                |
                <a href="<c:url value='/admin/cursos/eliminar/${c.id}'/>">Eliminar</a>
            </td>
        </tr>
    </c:forEach>
</table>

<p><a href="<c:url value='/home'/>">Volver al inicio</a></p>

</body>
</html>