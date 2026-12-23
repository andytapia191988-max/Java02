# LudiPeques

## Información académica

- Estudiante: Andrés Tapia
- Materia: Lenguajes de Programación II
- Proyecto: [LudiPeques](https://github.com/andytapia191988-max/Java02/tree/formularios-swing/ludipeques)

## Descripción

Aplicación académica desarrollada en Java para consultar y registrar productos y clientes mediante formularios Swing y repositorios TXT, JSON y MySQL.

## Estructura

- **Dominio:** entidades y atributos.
- **Aplicación:** servicios.
- **Infraestructura:** repositorios y acceso a datos.
- **Presentación:** interfaz de usuario.

## Requisitos

Java 17, Maven y Docker.

## Ejecución

Desde la raíz del repositorio:

```cmd
git switch formularios-swing
cd ludipeques\datos\docker
docker compose up -d
cd ..\..
mvn clean compile
mvn exec:java
```

Para inicializar la base de datos, consultar las [instrucciones de restauración](https://github.com/andytapia191988-max/Java02/blob/formularios-swing/README.md).
