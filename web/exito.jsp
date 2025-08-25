<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <title>¡Bienvenido a WebSalchiexpress!</title>
    <style>
        body { font-family: sans-serif; text-align: center; }
        .container { border: 1px solid #28a745; padding: 20px; width: 400px; margin: 50px auto; color: #155724; background-color: #d4edda; border-radius: 8px;}
    </style>
</head>
<body>
    <div class="container">
        <h1>¡Bienvenido a la familia WebSalchiexpress, ${attrNombre}! ✅</h1>
        <p>Tu cuenta ha sido creada exitosamente. ¡Ya puedes empezar a ordenar!</p>
        <hr>
        <p><strong>Email registrado:</strong> ${attrEmail}</p>
        <p><strong>Celular:</strong> ${attrCelular}</p>
        <br>
        <a href="index.html">Volver al inicio</a>
    </div>
</body>
</html>