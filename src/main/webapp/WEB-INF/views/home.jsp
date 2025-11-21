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
    <title>Inicio</title>
</head>
<body>
<h2>Bienvenido al Sistema de Capacitaciones</h2>

<p>
    <a href="<c:url value='/admin/cursos'/>">Panel Administración de Cursos</a>
</p>
<p>
    <a href="<c:url value='/empleado/cursos'/>">Ver cursos disponibles (Empleado)</a>
</p>

<form action="<c:url value='/logout'/>" method="post">
    <button type="submit">Cerrar sesión</button>
</form>

</body>
</html>