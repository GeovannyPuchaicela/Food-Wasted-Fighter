<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Nuevo Alimento</title>
</head>
<body>

    <h1>Agregar Nuevo Alimento</h1>

    <form action="${pageContext.request.contextPath}/AlimentoController" method="post">
        
        <input type="hidden" name="ruta" value="guardar">

        <div>
            <label>Nombre del Alimento:</label>
            <input type="text" name="nombre" required>
        </div>

        <div>
            <label>Categoría:</label>
            <select name="categoria">
                <option value="Verdura">Verdura</option>
                <option value="Lácteos">Lácteos</option>
                <option value="Cárnicos">Cárnicos</option>
                <option value="Frutas">Frutas</option>
                <option value="Despensa">Despensa</option>
            </select>
        </div>

        <div>
            <label>Cantidad:</label>
            <input type="number" name="cantidad" min="1" required>
        </div>

        <div>
            <label>Fecha de Caducidad:</label>
            <input type="date" name="fechaCaducidad" required>
        </div>

        <br>
        <button type="submit">Guardar Alimento</button>
        
        <a href="${pageContext.request.contextPath}/AlimentoController?ruta=listar">Cancelar</a>
        
    </form>

</body>
</html>