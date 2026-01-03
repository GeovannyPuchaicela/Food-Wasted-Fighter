<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<html>
<body>
    <h1>Lista de Alimentos</h1>
    <a href="jsp/nuevoAlimento.jsp">Nuevo Alimento</a>
    <table border="1">
        <tr>
            <th>ID</th><th>Nombre</th><th>Acciones</th>
        </tr>
        <c:forEach items="${lista}" var="a">
            <tr>
                <td>${a.idAlimento}</td>
                <td>${a.nombre}</td>
                <td>
                	<a href="${pageContext.request.contextPath}/AlimentoController?ruta=editar&id=${a.idAlimento}">Editar</a>
                    |
                    <a href="${pageContext.request.contextPath}/AlimentoController?ruta=confirmar&id=${a.idAlimento}">Eliminar</a>
                </td>
            </tr>
        </c:forEach>
    </table>
</body>
</html>