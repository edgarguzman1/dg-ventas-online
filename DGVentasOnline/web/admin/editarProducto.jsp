<%-- 
    Document   : editarProducto
    Created on : 30 nov 2026, 12:56:53 a.m.
    Author     : edgar
--%>


<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.util.List"%>
<%@page import="modelo.Categoria"%>
<%@page import="modelo.Producto"%>

<%
    Producto producto = (Producto) request.getAttribute("producto");
%>

<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <title>Editar producto</title>

    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
          rel="stylesheet">
</head>

<body class="bg-light">

    <div class="container py-5">

        <div class="card shadow-sm mx-auto" style="max-width: 700px;">

            <div class="card-body">

                <h1 class="mb-4">Editar producto</h1>

                <form action="${pageContext.request.contextPath}/admin/actualizar-producto"
                      method="post"
                      enctype="multipart/form-data">

                    <input type="hidden"
                           name="id_producto"
                           value="<%= producto.getIdProducto() %>">

                    <div class="mb-3">
                        <label class="form-label">Nombre del producto</label>
                        <input type="text"
                               name="nombre"
                               class="form-control"
                               value="<%= producto.getNombre() %>"
                               required>
                    </div>

                    <div class="mb-3">
                        <label class="form-label">Descripción</label>
                        <textarea name="descripcion"
                                  class="form-control"
                                  rows="4"
                                  required><%= producto.getDescripcion() %></textarea>
                    </div>

                    <div class="mb-3">
                        <label class="form-label">Precio</label>
                        <input type="number"
                               name="precio"
                               class="form-control"
                               step="0.01"
                               min="0"
                               value="<%= producto.getPrecio() %>"
                               required>
                    </div>

                    <div class="mb-3">
                        <label class="form-label">Cambiar imagen (opcional)</label>
                        <input type="file"
                               name="imagen"
                               class="form-control"
                               accept="image/*">
                    </div>

                    <div class="mb-3">
                        <label>Categoría:</label><br>

<select name="id_categoria" required>
    <option value="">Selecciona una categoría</option>

    <%
        List<Categoria> categorias =
                (List<Categoria>) request.getAttribute("categorias");

        if (categorias != null) {
            for (Categoria categoria : categorias) {
                if (categoria.isActiva()) {
    %>

    <option value="<%= categoria.getIdCategoria() %>"
        <%= categoria.getIdCategoria() == producto.getIdCategoria()
                ? "selected" : "" %>>

        <%= categoria.getNombre() %>

    </option>

    <%
                }
            }
        }
    %>
</select>

<br><br>
                    </div>

                    <div class="mb-3">
                        <label class="form-label">Disponible</label>
                        <select name="disponible" class="form-select">
                            <option value="true"
                                <%= producto.isDisponible() ? "selected" : "" %>>
                                Sí
                            </option>

                            <option value="false"
                                <%= !producto.isDisponible() ? "selected" : "" %>>
                                No
                            </option>
                        </select>
                    </div>

                    <button type="submit" class="btn btn-dark">
                        Guardar cambios
                    </button>

                    <a href="${pageContext.request.contextPath}/admin/productos"
                       class="btn btn-secondary">
                        Cancelar
                    </a>

                </form>

            </div>
        </div>

    </div>

</body>
</html>
