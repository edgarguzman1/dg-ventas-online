
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <title>Nueva categoría</title>

    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
          rel="stylesheet">
</head>

<body class="bg-light">

    <div class="container py-5">

        <div class="card shadow-sm mx-auto" style="max-width: 600px;">

            <div class="card-body">

                <h1 class="mb-4">Registrar categoría</h1>

                <form action="${pageContext.request.contextPath}/admin/guardar-categoria"
                      method="post">

                    <div class="mb-3">
                        <label class="form-label">Nombre de la categoría</label>

                        <input type="text"
                               name="nombre"
                               class="form-control"
                               maxlength="100"
                               required>
                    </div>

                    <div class="mb-3">
                        <label class="form-label">Descripción</label>

                        <textarea name="descripcion"
                                  class="form-control"
                                  rows="4"
                                  maxlength="255"
                                  required></textarea>
                    </div>

                    <button type="submit" class="btn btn-dark">
                        Guardar categoría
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
