# Java02 - LudiPeques

## Información académica

- Estudiante: Andrés Tapia
- Materia: Lenguajes de Programación II
- Proyecto: LudiPeques

## Avance de clase

La aplicación trabaja con las entidades Producto y Cliente. Se muestran sus registros
en dos pestañas de Java Swing y se cargan los campos del formulario al seleccionar
una fila. Grabar permite insertar un nuevo registro en la base de datos MySQL.
Borrar está visible, pero todavía no está implementado. No se modifica ni elimina
un registro existente desde el formulario.

Los datos iniciales son seis productos y diez clientes ficticios. Los archivos TXT
y JSON de las dos entidades se conservan como fuentes alternativas de lectura y
registro de los ejercicios anteriores.

## Organización

- dominio: Producto, Cliente y Configuracion.
- aplicacion: servicios y gestión de registros.
- infraestructura: repositorios TXT, JSON y JDBC, y fábricas de repositorios.
- presentacion: formularios Swing, tablas, consola y salida HTML.

## Ejecución

Requisitos: JDK 17 o posterior, Maven y Docker Desktop.

Desde la raíz del repositorio, en CMD:

```cmd
cd ludipeques\datos\docker
docker compose up -d
cd ..\..
mvn clean test
mvn exec:java
```

La configuración predeterminada se lee de config.json: DB, FORMULARIO,
MySQL en localhost:3308 y base ludipequesdb. Si la base se crea por primera vez,
se debe restaurar el respaldo. Desde la carpeta ludipeques, con Docker en ejecucion:

```cmd
docker cp datos\docker\respaldoludipequesdb.sql docker-mysql-1:/tmp/respaldoludipequesdb.sql
docker exec -it docker-mysql-1 bash -c "mysql -u root -p ludipequesdb < /tmp/respaldoludipequesdb.sql"
```

La restauracion reemplaza las tablas del respaldo; usarla al inicializar una base vacia.

Para consultar o practicar con los archivos de los ejercicios anteriores:

```cmd
mvn exec:java -Dexec.args="GESTION JSON"
mvn exec:java -Dexec.args="GESTION TXT"
mvn exec:java -Dexec.args="datos.txt VENTANA"
mvn exec:java -Dexec.args="HTML JSON"
```

Los archivos y MySQL son fuentes independientes; los registros nuevos se guardan
en la fuente configurada. El respaldo SQL documenta el avance inicial de clase.

## Evidencia y respaldo

El archivo [respaldoludipequesdb.sql](ludipeques/datos/docker/respaldoludipequesdb.sql)
contiene el respaldo de las tablas producto y cliente. El contenedor se configura
en ludipeques/datos/docker/compose.yml. Las credenciales son locales de práctica,
no deben reutilizarse en producción.
