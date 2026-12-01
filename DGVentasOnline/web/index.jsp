<%-- 
    Document   : index
    Created on : 29 nov 2026, 10:16:41 p.m.
    Author     : Edgar Guzman
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.util.List, modelo.Producto, modelo.Categoria"%>

<%
    if (request.getAttribute("productos") == null) {
        response.sendRedirect(
                request.getContextPath() + "/catalogo");
        return;
    }
%>

<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <title>DG Ventas Online | Catálogo</title>

    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
          rel="stylesheet">

    <style>
        body {
            background-color: #f8f8f8;
            font-family: Arial, sans-serif;
        }

        .navbar {
            background-color: #ffffff;
        }

        .marca {
            font-weight: bold;
            color: #222222;
            letter-spacing: 1px;
        }

        .portada {
            background-color: #f1e8e8;
            padding: 70px 20px;
            text-align: center;
        }

        .portada h1 {
            font-weight: bold;
            font-size: 42px;
        }

        .titulo-seccion {
            font-weight: bold;
            margin-bottom: 25px;
        }

        .producto {
            border: none;
            border-radius: 12px;
            overflow: hidden;
            transition: transform 0.2s;
        }

        .producto:hover {
            transform: translateY(-5px);
        }

        .imagen-producto {
            height: 260px;
            background-color: #ffffff;
            display: flex;
            align-items: center;
            justify-content: center;
            padding: 10px;
            font-size: 60px;
        }

        .precio {
            font-weight: bold;
            color: #a34d62;
            font-size: 20px;
        }

        footer {
            background-color: #222222;
            color: white;
            padding: 25px;
            text-align: center;
        }
    </style>
</head>

<body>

    <!-- Menú principal -->
    <nav class="navbar navbar-expand-lg shadow-sm">
        <div class="container">
            <a class="navbar-brand marca"
               href="${pageContext.request.contextPath}/catalogo">
                DG VENTAS ONLINE
            </a>

            <button class="navbar-toggler" type="button"
                    data-bs-toggle="collapse"
                    data-bs-target="#menuPrincipal">
                <span class="navbar-toggler-icon"></span>
            </button>

            <div class="collapse navbar-collapse" id="menuPrincipal">
                <ul class="navbar-nav ms-auto">
                    <li class="nav-item">
                        <a class="nav-link active"
                            href="${pageContext.request.contextPath}/catalogo">
                            Inicio
                    </a>
                    </li>
                    <li class="nav-item">
                        <a class="nav-link" href="${pageContext.request.contextPath}/catalogo#catalogo">
                            Catálogo
                        </a>
                    </li>
                    <li class="nav-item">
                        <a class="nav-link" href="#contacto">Contacto</a>
                    </li>
                </ul>
            </div>
        </div>
    </nav>

    <!-- Portada -->
    <section class="portada">
        <div class="container">
            <h1>Encuentra tu próximo outfit</h1>
            <p class="lead mt-3">
                Descubre nuestras prendas y encuentra tu estilo.
            </p>
            <a href="${pageContext.request.contextPath}/catalogo"
   class="btn btn-dark">
    Ver catálogo
    </a>
        </div>
    </section>

    <!-- Catálogo -->
    <section class="container py-5" id="catalogo">
        
<h2 class="titulo-seccion text-center">Nuestro catálogo</h2>

<%
    List<Categoria> categorias =
            (List<Categoria>) request.getAttribute("categorias");

    String categoriaSeleccionada =
            (String) request.getAttribute("categoriaSeleccionada");

    String buscar =
            (String) request.getAttribute("buscar");
%>

<form action="${pageContext.request.contextPath}/catalogo"
      method="get"
      class="row g-3 justify-content-center align-items-end mb-4">

    <!-- Buscador -->
    <div class="col-md-5">
        <label for="buscar" class="form-label">
            Buscar producto
        </label>

        <input type="text"
               name="buscar"
               id="buscar"
               class="form-control"
               placeholder="Ej. Playera Hugo BOSS"
               value="<%= buscar != null ? buscar : "" %>">
    </div>

    <!-- Filtro por categoría -->
    <div class="col-md-4">
        <label for="categoria" class="form-label">
            Filtrar por categoría
        </label>

        <select name="categoria"
                id="categoria"
                class="form-select"
                onchange="this.form.submit()">

            <option value="">Todas las categorías</option>

            <%
                if (categorias != null) {
                    for (Categoria categoria : categorias) {
            %>

            <option value="<%= categoria.getIdCategoria() %>"
                <%= categoriaSeleccionada != null
                    && categoriaSeleccionada.equals(
                        String.valueOf(categoria.getIdCategoria()))
                    ? "selected" : "" %>>

                <%= categoria.getNombre() %>

            </option>

            <%
                    }
                }
            %>

        </select>
    </div>

    <!-- Botón de búsqueda -->
    <div class="col-md-2">
        <button type="submit" class="btn btn-dark w-100">
            Buscar
        </button>
    </div>

</form>

<div class="row g-4">

            <%
    List<Producto> productos =
            (List<Producto>) request.getAttribute("productos");

    if (productos != null && !productos.isEmpty()) {
        for (Producto producto : productos) {
%>

    <div class="col-12 col-sm-6 col-lg-4">
        <div class="card producto shadow-sm">

            
<div class="imagen-producto">

    <% if (producto.getImagenUrl() != null
            && !producto.getImagenUrl().isEmpty()) { %>

        <img src="${pageContext.request.contextPath}/imagen-producto?nombre=<%= producto.getImagenUrl() %>"
             alt="<%= producto.getNombre() %>"
             style="width: 100%; height: 100%; object-fit: contain;">

    <% } else { %>

        👚

    <% } %>

</div>


            <div class="card-body">
                <h5 class="card-title">
                    <%= producto.getNombre() %>
                </h5>

                <p class="card-text text-muted">
                    <%= producto.getDescripcion() %>
                </p>

                <p class="precio">
                    $<%= String.format("%.2f", producto.getPrecio()) %>
                </p>

                <a href="${pageContext.request.contextPath}/detalle-producto?id=<%= producto.getIdProducto() %>"
                     class="btn btn-primary mb-2">
                        Ver producto
                </a>
                <a href="https://www.instagram.com/dgventascln/"
                   target="_blank"
                   class="btn btn-outline-dark">
                    Consultar por Instagram
                </a>
            </div>

        </div>
    </div>

<%
        }
    } else {
%>

    <div class="col-12 text-center">
        <p class="text-muted">
            Por el momento no hay productos disponibles.
        </p>
    </div>

<%
    }
%>
                    
        </div>
    </section>

    <!-- Contacto -->
    <section class="container text-center py-4" id="contacto">
        <h3>¿Te interesa alguna prenda?</h3>
        <p class="text-muted">
            Contáctanos por Instagram para consultar disponibilidad.
        </p>
    </section>

    <!-- Pie de página -->
    <footer>
        <p class="mb-0">
            © 2026 DG Ventas Online | Catálogo digital
        </p>
    </footer>

    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js">
    </script>

</body>
</html>

