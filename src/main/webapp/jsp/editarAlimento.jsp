<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<html>
<body>
    <h1>Editar Alimento</h1>

    <c:if test="${not empty mensajeError}">
        <p style="color:red">${mensajeError}</p>
    </c:if>

    <form action="${pageContext.request.contextPath}/AlimentoController" method="post">
        <input type="hidden" name="ruta" value="actualizar"/>
        <input type="hidden" name="id" value="${alimento.idAlimento}"/>

        <label>Nombre del Alimento:</label>
        <input type="text" name="nombre" value="${alimento.nombre}" required />
        <br/><br/>

        <label>Categoría:</label>
        <select name="categoria" required>
            <option value="Frutas"    ${alimento.categoria == 'Frutas' ? 'selected' : ''}>Frutas</option>
            <option value="Verduras"  ${alimento.categoria == 'Verduras' ? 'selected' : ''}>Verduras</option>
            <option value="Lácteos"   ${alimento.categoria == 'Lácteos' ? 'selected' : ''}>Lácteos</option>
            <option value="Carnes"    ${alimento.categoria == 'Carnes' ? 'selected' : ''}>Carnes</option>
            <option value="Conservas" ${alimento.categoria == 'Conservas' ? 'selected' : ''}>Conservas</option>
            <option value="Despensa"  ${alimento.categoria == 'Despensa' ? 'selected' : ''}>Despensa</option>
        </select>
        <br/><br/>

        <label>Cantidad:</label>
        <input type="number" name="cantidad" min="1" value="${alimento.cantidad}" required />
        <br/><br/>

        <label>Fecha de Caducidad:</label>
        <!-- java.sql.Date imprime yyyy-mm-dd, compatible con input date -->
        <input type="date" name="fechaCaducidad" value="${alimento.fechaCaducidad}" required />
        <br/><br/>

        <button type="submit">Guardar Cambios</button>
        <a href="${pageContext.request.contextPath}/AlimentoController?ruta=listar">Cancelar</a>
    </form>
</body>
</html>
