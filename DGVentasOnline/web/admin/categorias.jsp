
<%-- 
    Document   : categorias
    Created on : 30 nov 2026
    Author     : edgar
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.util.List"%>
<%@page import="modelo.Categoria"%>

<%
    List<Categoria> categorias =
            (List<Categoria>) request.getAttribute("categorias");
%>

<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <title>Administración de categorías</title>

    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
          rel="stylesheet">
</head>

<body class="bg-light">

    <div class="container py-5">

        <div class="card shadow-sm">

            <div class="card-body">

                <h1 class="mb-4">Administración de categorías</h1>

                <a href="${pageContext.request.contextPath}/admin/nueva-categoria"
                   class="btn btn-dark mb-3">
                    + Nueva categoría
                </a>

                <table class="table table-bordered table-striped">

                    <thead class="table-dark">
                        <tr>
                            <th>ID</th>
                            <th>Nombre</th>
                            <th>Descripción</th>
                            <th>Estado</th>
                            <th>Acciones</th>
                        </tr>
                    </thead>

                    <tbody>

                        <%
                            if (categorias != null) {
                                for (Categoria categoria : categorias) {
                        %>

                        <tr>
                            <td><%= categoria.getIdCategoria() %></td>
                            <td><%= categoria.getNombre() %></td>
                            <td><%= categoria.getDescripcion() %></td>

                            <td>
                                <%= categoria.isActiva()
                                        ? "Activa" : "Inactiva" %>
                            </td>

                            <td>
                                <div class="d-flex gap-2">

                                    <a href="${pageContext.request.contextPath}/admin/editar-categoria?id=<%= categoria.getIdCategoria() %>"
                                       class="btn btn-sm btn-primary">
                                        Editar
                                    </a>

                                    <% if (categoria.isActiva()) { %>

                                        <a href="${pageContext.request.contextPath}/admin/cambiar-estado-categoria?id=<%= categoria.getIdCategoria() %>&activa=false"
                                           class="btn btn-sm btn-warning"
                                           onclick="return confirm('¿Deseas desactivar esta categoría?');">
                                            Desactivar
                                        </a>

                                    <% } else { %>

                                        <a href="${pageContext.request.contextPath}/admin/cambiar-estado-categoria?id=<%= categoria.getIdCategoria() %>&activa=true"
                                           class="btn btn-sm btn-success"
                                           onclick="return confirm('¿Deseas activar esta categoría?');">
                                            Activar
                                        </a>

                                    <% } %>

                                </div>
                            </td>
                        </tr>

                        <%
                                }
                            }
                        %>

                    </tbody>

                </table>

                <a href="${pageContext.request.contextPath}/admin/productos"
                   class="btn btn-secondary">
                    Regresar a productos
                </a>

            </div>
        </div>

    </div>

</body>
</html>
