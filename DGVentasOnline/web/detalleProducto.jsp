
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="modelo.Producto"%>

<%
    Producto producto =
            (Producto) request.getAttribute("producto");
%>

<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <title>Detalle del producto | DG Ventas Online</title>

    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
          rel="stylesheet">

    <style>
        body {
            background-color: #f8f8f8;
            font-family: Arial, sans-serif;
        }

        .detalle {
            background-color: white;
            border-radius: 12px;
            padding: 30px;
        }

        .imagen-producto {
            width: 100%;
            height: 450px;
            object-fit: contain;
            background-color: #f1e8e8;
            border-radius: 10px;
        }

        .precio {
            font-weight: bold;
            color: #a34d62;
            font-size: 28px;
        }
    </style>
</head>

<body>

    <div class="container py-5">

        <a href="${pageContext.request.contextPath}/catalogo"
           class="btn btn-secondary mb-4">
            ← Regresar al catálogo
        </a>

        <div class="detalle shadow-sm">

            <div class="row g-4">

                <div class="col-md-6">

                    <% if (producto.getImagenUrl() != null
                            && !producto.getImagenUrl().isEmpty()) { %>

                        <img src="${pageContext.request.contextPath}/imagen-producto?nombre=<%= producto.getImagenUrl() %>"
                             alt="<%= producto.getNombre() %>"
                             class="imagen-producto">

                    <% } else { %>

                        <div class="imagen-producto d-flex align-items-center justify-content-center">
                            <span style="font-size: 100px;">👚</span>
                        </div>

                    <% } %>

                </div>

                <div class="col-md-6">

                    <h1 class="mb-3">
                        <%= producto.getNombre() %>
                    </h1>

                    <p class="text-muted">
                        <%= producto.getDescripcion() %>
                    </p>

                    <p class="precio">
                        $<%= String.format("%.2f", producto.getPrecio()) %>
                    </p>

                    <p class="text-success">
                        Producto disponible
                    </p>

                    <a href="https://www.instagram.com/dgventascln/"
                       target="_blank"
                       class="btn btn-dark btn-lg">
                        Consultar por Instagram
                    </a>

                </div>

            </div>

        </div>

    </div>

</body>
</html>
