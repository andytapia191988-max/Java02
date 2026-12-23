# LudiPeques - MySQL y JDBC

## Estado de clase

- Base de datos: ludipequesdb.
- Tablas: producto (6 registros) y cliente (10 registros ficticios).
- Grabar inserta registros nuevos mediante PreparedStatement.
- Borrar aún no está implementado.
- La ventana indica Base de datos MySQL cuando se usa JDBC.

## Iniciar y comprobar MySQL

Desde CMD de Windows, dentro del proyecto:

```cmd
cd datos\docker
docker compose up -d
docker ps
docker exec -it docker-mysql-1 mysql -u root -p ludipequesdb
```

Dentro de MySQL:

```sql
SHOW TABLES;
SELECT * FROM producto;
SELECT * FROM cliente;
```

## Ejecutar el formulario

Desde la carpeta ludipeques:

```cmd
mvn clean test
mvn exec:java
```

La aplicación lee config.json. Docker expone el puerto 3308 de Windows.

## Respaldo y restauración

El respaldo de clase se encuentra en datos/docker/respaldoludipequesdb.sql.
Para restaurarlo en una base recién creada (la restauración reemplaza el contenido
de las tablas indicadas en el respaldo), desde ludipeques:

```cmd
docker cp datos\docker\respaldoludipequesdb.sql docker-mysql-1:/tmp/respaldoludipequesdb.sql
docker exec -it docker-mysql-1 bash
```

Dentro del contenedor:

```sh
mysql -u root -p ludipequesdb < /tmp/respaldoludipequesdb.sql
exit
```

Verificar las dos tablas y sus registros con las consultas anteriores.
La configuración y las credenciales son únicamente para este ejercicio local.
