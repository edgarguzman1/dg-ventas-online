<%-- 
    Document   : nuevoProducto
    Created on : 29 nov 2026, 11:52:56 p.m.
    Author     : Edgar Guzman
--%>


<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.util.List, modelo.Categoria"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Nuevo producto</title>
</head>
<body>

    <h1>Registrar nuevo producto</h1>

    <form action="${pageContext.request.contextPath}/admin/guardar-producto"
          method="post"
          enctype="multipart/form-data">

        <label>Nombre del producto:</label><br>
        <input type="text" name="nombre" required>
        <br><br>

        <label>Descripción:</label><br>
        <textarea name="descripcion" rows="4" cols="40" required></textarea>
        <br><br>

        <label>Precio:</label><br>
        <input type="number" name="precio" step="0.01" min="0" required>
        <br><br>

        <label>Seleccionar imagen del producto:</label><br>
        <input type="file" name="imagen" accept="image/*">
        <br><br>

        <label>Categoría:</label><br>

        <select name="id_categoria" required>

            <option value="">
                Selecciona una categoría
            </option>

            <%
                List<Categoria> categorias =
                        (List<Categoria>) request.getAttribute("categorias");

                if (categorias != null) {
                    for (Categoria categoria : categorias) {
                        if (categoria.isActiva()) {
            %>

            <option value="<%= categoria.getIdCategoria() %>">
                <%= categoria.getNombre() %>
            </option>

            <%
                        }
                    }
                }
            %>

        </select>

        <br><br>

        <button type="submit">Guardar producto</button>

    </form>

    <br>

    <a href="${pageContext.request.contextPath}/admin/productos">
        Regresar a productos
    </a>

</body>
</html>

