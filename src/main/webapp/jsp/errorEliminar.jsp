<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Error al Eliminar</title>
    
</head>
<body>
    <div>
        <h1>¡Ups! No se pudo eliminar</h1>
        <p>Hubo un problema al intentar eliminar el alimento seleccionado.</p>
        <p><strong>Motivo:</strong> ${mensajeError}</p>
        <a href="AlimentoController?ruta=listar" class="btn-volver">Volver a la lista</a>
    </div>
</body>
</html>