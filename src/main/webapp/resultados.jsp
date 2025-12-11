<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>Resultado</title>
</head>
<body>

<%
    String codigo = (String) request.getAttribute("codigo");
    boolean existe = (boolean) request.getAttribute("existe");
%>

<h2>Resultado de Validación</h2>

<p>Código ingresado: <b><%= codigo %></b></p>

<% if (existe) { %>
    <h3 style="color:green;">El código existe</h3>
<% } else { %>
    <h3 style="color:red;">El código NO existe</h3>
<% } %>

<a href="index.jsp">Volver</a>

</body>
</html>
