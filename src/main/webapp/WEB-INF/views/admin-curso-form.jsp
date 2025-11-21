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
    <title>Formulario Curso</title>
</head>
<body>
<h2>Curso</h2>

<form action="<c:url value='/admin/cursos'/>" method="post">
    <input type="hidden" name="id" value="${curso.id}"/>

    <label>Nombre:</label>
    <input type="text" name="nombre" value="${curso.nombre}"/><br/>

    <label>Descripción:</label>
    <textarea name="descripcion">${curso.descripcion}</textarea><br/>

    <label>Cupos:</label>
    <input type="number" name="cupos" value="${curso.cupos}"/><br/>

    <label>Instructor:</label>
    <select name="instructor.id">
        <c:forEach var="inst" items="${instructores}">
            <option value="${inst.id}" <c:if test="${curso.instructor != null && curso.instructor.id == inst.id}">selected</c:if>>
                    ${inst.nombre}
            </option>
        </c:forEach>
    </select><br/>

    <button type="submit">Guardar</button>
</form>

<p><a href="<c:url value='/admin/cursos'/>">Volver</a></p>
</body>
</html>