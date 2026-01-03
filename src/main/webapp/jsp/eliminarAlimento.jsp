<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Inventario de Alimentos</title>
</head>
<body>
    <h1>Confirmar Eliminación</h1>
    <p>¿Estás seguro de que deseas eliminar el alimento: <strong>${alimento.nombre}</strong>?</p>
    
    <ul>
        <li>Categoría: ${alimento.categoria}</li>
        <li>Cantidad: ${alimento.cantidad}</li>
    </ul>

    <a href="${pageContext.request.contextPath}/AlimentoController?ruta=eliminar&id=${alimento.idAlimento}" 
       style="color: red; font-weight: bold;">SÍ, ELIMINAR DEFINITIVAMENTE</a>
    
    <br><br>
    
    <a href="../AlimentoController?ruta=listar">No, cancelar y volver</a>
</body>
</html>