# DG Ventas Online

Sistema web de catálogo digital para DG Ventas Online, un negocio dedicado a la venta de ropa.

## Tabla de contenidos

1. [Descripción del proyecto](#1-descripción-del-proyecto)
2. [Problema identificado](#2-problema-identificado)
3. [Solución propuesta](#3-solución-propuesta)
4. [Arquitectura](#4-arquitectura)
5. [Tecnologías y requisitos](#5-tecnologías-y-requisitos)
6. [Instalación del ambiente de desarrollo](#6-instalación-del-ambiente-de-desarrollo)
7. [Configuración del proyecto](#7-configuración-del-proyecto)
8. [Ejecución y pruebas](#8-ejecución-y-pruebas)
9. [Manual de usuario](#9-manual-de-usuario)
10. [Manual de administrador](#10-manual-de-administrador)
11. [Guía de contribución](#11-guía-de-contribución)
12. [Roadmap](#12-roadmap)

## 1. Descripción del proyecto

DG Ventas Online es una aplicación web diseñada para facilitar la publicación y consulta de productos de un negocio dedicado a la venta de ropa.

El sistema cuenta con un catálogo digital donde los clientes pueden consultar los productos disponibles, visualizar sus características y contactar al negocio mediante Instagram para realizar sus compras.

También dispone de un módulo administrativo que permite gestionar los productos y las categorías, así como controlar el acceso de los usuarios autorizados.

## 2. Problema identificado

El negocio realiza la promoción de sus productos principalmente mediante WhatsApp e Instagram, sin contar con un catálogo digital centralizado.

Esto dificulta mantener organizados los productos y ofrecer a los clientes un espacio donde puedan consultar fácilmente las prendas disponibles.

## 3. Solución propuesta

Se desarrolló una aplicación web que permite:

- Mostrar un catálogo público de productos.
- Organizar los productos por categorías.
- Consultar fotografías, descripciones y precios.
- Mostrar únicamente los productos disponibles.
- Administrar productos y categorías.
- Controlar el acceso de usuarios administrativos.
- Facilitar el contacto con el negocio mediante Instagram.

## 4. Arquitectura

La aplicación utiliza el patrón de arquitectura MVC (Modelo-Vista-Controlador).

Sus principales componentes son:

- **Modelo:** contiene las clases que representan la información del sistema, como productos, categorías y usuarios.
- **Vista:** utiliza páginas JSP, HTML, CSS y Bootstrap para mostrar la información al usuario.
- **Controlador:** utiliza Servlets para recibir las solicitudes, procesar las operaciones y comunicarse con el modelo.
- **DAO:** contiene las operaciones necesarias para consultar y modificar la información almacenada en MySQL.
- **Base de datos:** MySQL almacena los productos, categorías y usuarios.
- **Servidor de aplicaciones:** GlassFish permite ejecutar la aplicación web.

El diagrama de arquitectura se encuentra en la documentación del proyecto.

## 5. Tecnologías y requisitos

### Tecnologías utilizadas

| Tecnología | Función |
|---|---|
| Java 17 | Lenguaje de programación |
| JSP | Desarrollo de vistas |
| Servlets | Procesamiento de solicitudes |
| HTML y CSS | Estructura y diseño |
| Bootstrap | Diseño adaptable |
| MySQL | Base de datos |
| GlassFish 8 | Servidor de aplicaciones |
| NetBeans | Entorno de desarrollo |
| Git y GitHub | Control de versiones |
| JUnit 4 | Pruebas unitarias |

### Requisitos de software

Para instalar y ejecutar DG Ventas Online se requiere contar con las siguientes herramientas:

| Herramienta | Versión |
|---|---|
| Java JDK | 26 |
| NetBeans IDE | Compatible con Java 26 y proyectos web Jakarta EE |
| GlassFish Server | 8 |
| MySQL Server | 8.4.5 |
| MySQL Connector/J | 26.10.0 |
| JUnit | 4.13.2 |
| Hamcrest | 1.3 |
| Bootstrap | 5 |

### Dependencias del proyecto

Los archivos necesarios para la conexión con MySQL y las pruebas unitarias se encuentran dentro de la carpeta `DGVentasOnline/lib`:

- `mysql-connector-j-26.10.0.jar`
- `hamcrest-core-1.3.jar`

El proyecto utiliza JSP, Servlets, Jakarta EE 11 y MySQL para el funcionamiento de la aplicación.

## 6. Instalación del ambiente de desarrollo

Para instalar y ejecutar el proyecto localmente se deben seguir los siguientes pasos:

### Instalación de herramientas

1. Instalar Java JDK 26. El proyecto está configurado para utilizar compatibilidad de compilación con Java 17.
2. Instalar Apache NetBeans IDE.
3. Instalar GlassFish Server 8 y configurarlo en NetBeans.
4. Instalar MySQL Server 8.4.5.
5. Instalar MySQL Workbench para administrar la base de datos.

### Descarga del proyecto

6. Clonar el repositorio de GitHub mediante el siguiente comando:

   ```bash
   git clone https://github.com/edgarguzman1/dg-ventas-online.git
   ```

7. Abrir NetBeans y seleccionar la opción File → Open Project.
8. Localizar y abrir la carpeta `DGVentasOnline`.
9. Verificar que las bibliotecas del proyecto estén disponibles en la carpeta `lib`.

### Preparación de la base de datos

10. Abrir MySQL Workbench y conectarse al servidor MySQL.
11. Abrir el archivo `DGVentasOnline/database/dg_ventas_online.sql` incluido en el repositorio.
12. Ejecutar el script SQL para crear las tablas e insertar los datos iniciales.
13. Verificar que se haya creado la base de datos `dg_ventas_online` con las tablas `categorias`, `productos`, `roles` y `usuarios`.

### Configuración y ejecución

14. Configurar la conexión con la base de datos MySQL en el proyecto.
15. Verificar que GlassFish Server 8 esté registrado y seleccionado como servidor de ejecución.
16. Ejecutar el proyecto desde NetBeans.
17. Abrir la aplicación en el navegador y comprobar que el catálogo de productos se muestre correctamente.

## 7. Configuración del proyecto

La aplicación requiere configurar la conexión a la base de datos MySQL y verificar que el controlador JDBC esté disponible para su funcionamiento.

### Conexión a la base de datos

La conexión con MySQL se configura en la clase `Conexion.java`, ubicada en el paquete `util`.

Los parámetros utilizados en el ambiente de desarrollo son:

- Servidor: `localhost`
- Puerto: `3306`
- Base de datos: `dg_ventas_online`
- Usuario: `root`
- Contraseña: `1234`

Para ejecutar el proyecto en otro equipo, se deben modificar los valores de conexión en la clase `Conexion.java`, de acuerdo con el usuario, contraseña y configuración del servidor MySQL instalado.

También se debe verificar que el controlador JDBC de MySQL esté disponible para la aplicación.

No se recomienda publicar contraseñas reales en el repositorio.

### Configuración de imágenes

Las imágenes de los productos se almacenan en una carpeta externa llamada `uploads`, ubicada fuera del directorio de despliegue de la aplicación.

El sistema obtiene automáticamente la carpeta del usuario de Windows y utiliza la siguiente estructura:

`C:\Users\NombreDeUsuario\DGVentasOnline\uploads`

Por ejemplo, en el equipo de desarrollo se utiliza:

`C:\Users\edgar\DGVentasOnline\uploads`

Para ejecutar el proyecto en otro equipo, se debe crear la carpeta `DGVentasOnline` dentro del directorio del usuario de Windows y, dentro de ella, la carpeta `uploads`.

No es necesario modificar la ruta en el código, ya que se obtiene automáticamente mediante `System.getProperty("user.home")`.

La base de datos almacena el nombre del archivo de imagen de cada producto.

## 8. Ejecución y pruebas

### Ejecutar la aplicación

1. Abrir el proyecto en NetBeans.
2. Verificar la conexión con MySQL.
3. Confirmar que GlassFish esté iniciado.
4. Ejecutar el proyecto.
5. Abrir la dirección local de la aplicación en el navegador.

La aplicación se ejecuta localmente mediante el servidor GlassFish.

### Ejecutar pruebas unitarias

El proyecto incluye una prueba unitaria llamada `ProductoTest.java`, desarrollada con JUnit 4.

Esta prueba verifica el funcionamiento de los métodos para asignar y consultar información de un producto.

Para ejecutarla desde NetBeans:

1. Abrir el proyecto.
2. Localizar la carpeta Test Packages.
3. Seleccionar `ProductoTest.java`.
4. Ejecutar el archivo de prueba.
5. Revisar los resultados obtenidos.

La prueba se ejecutó correctamente en NetBeans, con una prueba realizada, cero errores y cero fallas.

## 9. Manual de usuario

El catálogo público permite a los clientes consultar los productos disponibles sin necesidad de iniciar sesión.

### Funciones principales

1. **Consultar catálogo:** ingresar a la página principal para visualizar los productos disponibles.
2. **Consultar categorías:** seleccionar una categoría para localizar productos específicos.
3. **Ver productos:** consultar la imagen, nombre, descripción y precio de cada producto.
4. **Contactar al negocio:** utilizar el enlace de Instagram para comunicarse con DG Ventas Online y solicitar información o realizar una compra.

### Uso del catálogo

1. Abrir la aplicación desde el navegador.
2. Explorar los productos que aparecen en la página principal.
3. Seleccionar una categoría para filtrar los productos.
4. Revisar la información y el precio de los productos disponibles.
5. Utilizar el enlace de Instagram para contactar al negocio.


## 10. Manual de administrador

El módulo administrativo permite gestionar la información del catálogo de DG Ventas Online. Para acceder a estas funciones es necesario iniciar sesión con una cuenta autorizada.

### Inicio de sesión

1. Ingresar a la pantalla de acceso administrativo.
2. Capturar el usuario y la contraseña.
3. Presionar el botón para iniciar sesión.
4. Si las credenciales son correctas, ingresar al panel administrativo.

### Administración de productos

El administrador puede realizar las siguientes acciones:

- Registrar nuevos productos.
- Modificar la información de los productos.
- Agregar o cambiar imágenes.
- Asignar productos a una categoría.
- Cambiar la disponibilidad de los productos.

### Administración de categorías

El módulo permite:

- Registrar nuevas categorías.
- Modificar las categorías existentes.
- Organizar los productos de acuerdo con su categoría.

### Cierre de sesión

El administrador puede cerrar su sesión para salir del panel administrativo y evitar accesos no autorizados.

## 11. Guía de contribución

Para contribuir al proyecto se debe seguir este procedimiento:

1. Clonar el repositorio:

   ```bash
   git clone https://github.com/edgarguzman1/dg-ventas-online.git
   ```

2. Ingresar a la carpeta del repositorio:

   ```bash
   cd dg-ventas-online
   ```

3. Cambiar a la rama de desarrollo:

   ```bash
   git checkout develop
   ```

4. Crear una nueva rama para los cambios:

   ```bash
   git checkout -b feature/nombre-de-la-mejora
   ```

5. Realizar los cambios necesarios en el código.

6. Guardar los cambios mediante un commit:

   ```bash
   git add .
   git commit -m "Descripción de los cambios realizados"
   ```

7. Publicar la rama:

   ```bash
   git push origin feature/nombre-de-la-mejora
   ```

8. Crear un Pull Request hacia la rama `develop`.

9. Esperar la revisión y aprobación antes de integrar los cambios.

## 12. Roadmap

Para futuras versiones de DG Ventas Online se consideran las siguientes mejoras, con el objetivo de ampliar las funcionalidades del sistema y mejorar la experiencia de los usuarios:

- Implementar un módulo completo para administrar usuarios.
- Incorporar recuperación y cambio de contraseñas.
- Mejorar la experiencia de navegación del catálogo.
- Agregar filtros de búsqueda de productos.
- Implementar un carrito de compras.
- Incorporar un módulo de pedidos y seguimiento de compras.
- Evaluar la implementación de pagos en línea.
- Mejorar las opciones de reportes administrativos.

Estas mejoras podrán desarrollarse de acuerdo con las necesidades del negocio y las prioridades de futuras versiones del proyecto.

## Autor

Proyecto desarrollado por Edgar Osvaldo Guzman Garcia **DGVentasOnline**.

Repositorio: https://github.com/edgarguzman1/dg-ventas-online
