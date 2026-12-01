<%-- 
    Document   : productos
    Created on : 29 nov 2026, 11:50:10 p.m.
    Author     : Edgar Guzman
--%>


<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.util.List, modelo.Producto"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Administrar productos</title>
</head>
<body>

    <h1>Administración de productos</h1>

<p>
    <a href="${pageContext.request.contextPath}/cerrar-sesion">
        <button type="button">Cerrar sesión</button>
    </a>
</p>

    <p>
        <a href="${pageContext.request.contextPath}/admin/nuevo-producto">
            <button type="button">+ Nuevo producto</button>
        </a>
    </p>

    <p>En esta sección se muestran los productos registrados.</p>

    <table border="1" cellpadding="10">

        <tr>
            <th>ID</th>
            <th>Imagen</th>
            <th>Nombre</th>
            <th>Descripción</th>
            <th>Precio</th>
            <th>Disponible</th>
            <th>Acciones</th>
        </tr>

        <%
            List<Producto> productos =
                    (List<Producto>) request.getAttribute("productos");

            if (productos != null) {
                for (Producto producto : productos) {
        %>

        <tr>

            <td>
                <%= producto.getIdProducto() %>
            </td>

            <td>
                <% if (producto.getImagenUrl() != null
                        && !producto.getImagenUrl().isEmpty()) { %>

                    <img src="<%= request.getContextPath() %>/imagen-producto?nombre=<%= producto.getImagenUrl() %>"
                         alt="<%= producto.getNombre() %>"
                         width="70"
                         height="70"
                         style="object-fit: cover;">

                <% } else { %>

                    Sin imagen

                <% } %>
            </td>

            <td>
                <%= producto.getNombre() %>
            </td>

            <td>
                <%= producto.getDescripcion() %>
            </td>

            <td>
                $<%= producto.getPrecio() %>
            </td>

            <td>
                <%= producto.isDisponible() ? "Sí" : "No" %>
            </td>

            
<td>
    <a href="${pageContext.request.contextPath}/admin/editar-producto?id=<%= producto.getIdProducto() %>">
        Editar
    </a>

    <a href="${pageContext.request.contextPath}/admin/eliminar-producto?id=<%= producto.getIdProducto() %>"
       onclick="return confirm('¿Estás seguro de eliminar este producto?');">
        Eliminar
    </a>
</td>


        </tr>

        <%
                }
            }
        %>

    </table>

</body>
</html>
