
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="modelo.Categoria"%>
<%@page import="java.net.URLEncoder"%>

<%
    Categoria categoria =
            (Categoria) request.getAttribute("categoria");

    if (categoria == null) {
        response.sendRedirect(
                request.getContextPath() + "/admin/categorias");
        return;
    }
%>

<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <title>Editar categoría</title>

    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
          rel="stylesheet">
</head>

<body class="bg-light">

    <div class="container py-5">

        <div class="card shadow-sm mx-auto" style="max-width: 700px;">

            <div class="card-body">

                <h1 class="mb-4">Editar categoría</h1>

                <form action="${pageContext.request.contextPath}/admin/actualizar-categoria"
                      method="post">

                    <input type="hidden"
                           name="id_categoria"
                           value="<%= categoria.getIdCategoria() %>">

                    <div class="mb-3">
                        <label class="form-label">
                            Nombre de la categoría
                        </label>

                        <input type="text"
                               name="nombre"
                               class="form-control"
                               value="<%= categoria.getNombre() %>"
                               required>
                    </div>

                    <div class="mb-3">
                        <label class="form-label">
                            Descripción
                        </label>

                        <textarea name="descripcion"
                                  class="form-control"
                                  rows="4"
                                  required><%= categoria.getDescripcion() %></textarea>
                    </div>

                    <button type="submit" class="btn btn-dark">
                        Guardar cambios
                    </button>

                    <a href="${pageContext.request.contextPath}/admin/categorias"
                       class="btn btn-secondary">
                        Cancelar
                    </a>

                </form>

            </div>
        </div>

    </div>

</body>
</html>
