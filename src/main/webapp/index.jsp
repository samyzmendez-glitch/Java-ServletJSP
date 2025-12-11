<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>Validación de Código</title>
</head>
<body>

    <h2>Validación de Firma Biométrica</h2>

    <form action="validar" method="POST">
        <label>Ingrese el código de verificación:</label><br><br>

        <input type="text" name="codigo" placeholder="ABCD1234" required>
        <br><br>

        <button type="submit">Consultar</button>
    </form>

</body>
</html>
