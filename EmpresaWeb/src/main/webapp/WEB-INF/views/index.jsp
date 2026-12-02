<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Gestión de empleados y nóminas de Garrido Enterprise</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilos.css">
</head>
<body>

<header>
    <h1>Gestión de empleados y nóminas de Garrido Enterprise</h1>
</header>

<main>
    <h2>Menú</h2>

    <ul class="menu">
        <li><a class="boton" href="${pageContext.request.contextPath}/empleados">Mostrar todos los empleados</a></li>
        <li><a class="boton" href="${pageContext.request.contextPath}/salario">Mostrar el salario de un empleado</a></li>
        <li><a class="boton" href="${pageContext.request.contextPath}/empleados/buscar">Modificar los datos de un empleado</a></li>
    </ul>

    <button type="button" class="boton secundario" onclick="history.back()">Volver</button>
</main>

</body>
</html>