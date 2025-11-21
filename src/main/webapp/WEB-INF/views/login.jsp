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
    <title>Login - Sistema de Capacitaciones</title>
</head>
<body>
<h2>Ingreso al sistema</h2>

<c:if test="${param.error != null}">
    <p style="color:red;">Credenciales inválidas</p>
</c:if>
<c:if test="${param.logout != null}">
    <p style="color:green;">Sesión cerrada correctamente</p>
</c:if>

<!-- OJO: ahora el POST va a /login -->
<form action="<c:url value='/login'/>" method="post">
    <label>Usuario:</label>
    <input type="text" name="username"/><br/>

    <label>Contraseña:</label>
    <input type="password" name="password"/><br/>

    <button type="submit">Ingresar</button>
</form>

</body>
</html>