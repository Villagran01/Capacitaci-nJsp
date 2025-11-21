<%--
  Created by IntelliJ IDEA.
  User: Ralen
  Date: 13-11-2025
  Time: 21:37
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Cursos Disponibles</title>
</head>
<body>
<h2>Cursos Disponibles</h2>

<table border="1">
    <tr>
        <th>Nombre</th>
        <th>Descripción</th>
        <th>Instructor</th>
        <th>Acción</th>
    </tr>
    <c:forEach var="c" items="${cursos}">
        <tr>
            <td>${c.nombre}</td>
            <td>${c.descripcion}</td>
            <td><c:out value="${c.instructor != null ? c.instructor.nombre : 'Sin instructor'}"/></td>
            <td>
                <form action="<c:url value='/empleado/cursos/inscribir/${c.id}'/>" method="post">
                    <button type="submit">Inscribirme</button>
                </form>
            </td>
        </tr>
    </c:forEach>
</table>

<p><a href="<c:url value='/home'/>">Volver al inicio</a></p>

</body>
</html>