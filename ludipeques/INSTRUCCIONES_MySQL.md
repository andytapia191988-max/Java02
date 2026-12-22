# LudiPeques - Integracion MySQL (JDBC)

## Aplicar la actualizacion

1. Haz una copia de seguridad del proyecto actual C:\Java\Java02\ludipeques.
2. Extrae este ZIP y copia su contenido dentro de la raiz de ludipeques.
   Acepta reemplazar los archivos indicados. No se incluyen datos, volumen, clases Producto/Cliente ni pantallas.
3. En CMD, comprueba que Docker y el contenedor MySQL estan activos:

   cd /d C:\Java\Java02\ludipeques\datos\docker
   docker compose up -d
   docker ps

4. La base ludipequesdb debe contener las tablas producto y cliente creadas previamente.
5. En CMD, compila y ejecuta:

   cd /d C:\Java\Java02\ludipeques
   mvn clean install
   mvn exec:java "-Dexec.args=--config config.json"

El archivo config.json selecciona DB y VENTANA, siguiendo la configuracion de clase. Para comprobar primero sin GUI, cambia tipoSalida a CONSOLA. Las opciones de salida son CONSOLA, VENTANA, HTML y FORMULARIO. FORMULARIO permite consultar, agregar, modificar y borrar mediante los repositorios existentes. Los modos TXT y JSON siguen disponibles; cambia tipoEntrada y deja nombreArchivo en null para ambas entidades. Los comandos anteriores tambien se conservan.

La conexion utiliza el puerto 3308 de Windows, que Docker redirige a 3306. Las credenciales incluidas corresponden exclusivamente a la configuracion local del ejercicio; no usarlas en produccion ni publicar credenciales reales en GitHub.

## Cambios
- pom.xml: controlador JDBC MySQL Connector/J 8.4.0.
- config.json y Configuracion: seleccion de entrada y datos de conexion.
- ConfiguracionRepositorio: lectura de la configuracion DB, conservando tipoArchivo y canalSalida anteriores.
- ConexionDB: apertura de conexiones JDBC.
- RepositorioDB: lectura y persistencia transaccional compartida.
- ProductoRepositorioDB y ClienteRepositorioDB: conversion entre filas SQL y entidades.
- Fabricas existentes: seleccionan TXT, JSON o DB.
- App: seleccion de entrada; reutiliza las salidas existentes.
- RegistroGestion: mensaje de error independiente del tipo de almacenamiento.

## Verificacion
Compilacion directa con JDK 17: correcta.
Pruebas unitarias ejecutadas con JUnit local: 15/15 correctas.
Maven no pudo ejecutarse en la sesion por permisos de su cache local. No se pudo probar JDBC en vivo porque el controlador MySQL no estaba disponible en dicha sesion. Ejecutar mvn clean install desde tu CMD para completar esa validacion.
El formulario sigue el modelo de lista de registros del proyecto original, concebido para una sesion de gestion a la vez.
