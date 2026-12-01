<%-- 
    Document   : login
    Created on : 30 nov 2026, 1:33:57 a.m.
    Author     : Edgar Guzman
--%>


<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Iniciar sesión - DG Ventas Online</title>

    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
          rel="stylesheet">
</head>

<body class="bg-light">

    <div class="container mt-5">

        <div class="row justify-content-center">

            <div class="col-md-5">

                <div class="card shadow">

                    <div class="card-body p-4">

                        <h2 class="text-center mb-4">
                            DG Ventas Online
                        </h2>

                        <h5 class="text-center mb-4">
                            Iniciar sesión
                        </h5>

                        <% if (request.getParameter("error") != null) { %>

                            <div class="alert alert-danger">
                                Usuario o contraseña incorrectos.
                            </div>

                        <% } %>

                        <form action="${pageContext.request.contextPath}/login"
                              method="POST">

                            <div class="mb-3">

                                <label class="form-label">
                                    Nombre de usuario
                                </label>

                                <input type="text"
                                       name="nombre_usuario"
                                       class="form-control"
                                       required>

                            </div>

                            <div class="mb-3">

                                <label class="form-label">
                                    Contraseña
                                </label>

                                <input type="password"
                                       name="contrasena"
                                       class="form-control"
                                       required>

                            </div>

                            <button type="submit"
                                    class="btn btn-dark w-100">
                                Ingresar
                            </button>

                        </form>

                    </div>

                </div>

            </div>

        </div>

    </div>

</body>
</html>
