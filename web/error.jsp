<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <title>Error en el Registro</title>
    <style>
        body { font-family: sans-serif; text-align: center; }
        .container { border: 1px solid #d9534f; padding: 20px; width: 400px; margin: 50px auto; color: #d9534f; }
    </style>
</head>
<body>
    <div class="container">
        <h1>¡Oops! Hubo un error ❌</h1>
        
        <%-- Mostramos el mensaje de error que enviamos desde el servlet --%>
        <p>${attrError}</p>
        
        <br>
        <a href="index.html">Volver a intentarlo</a>
    </div>
</body>
</html>
