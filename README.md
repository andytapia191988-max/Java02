# Java02 — LudiPeques

## Información académica

- Estudiante: Andrés Tapia
- Materia: Lenguajes de Programación II
- Proyecto: LudiPeques

## Descripción

Aplicación académica en Java para consultar y presentar productos y clientes desde archivos TXT y JSON, mediante consola o ventanas de Java Swing. Incluye una ventana de gestión con formularios y operaciones de registro durante la sesión. Los datos de clientes son ficticios.

## Requisitos

- JDK 17 o compatible con Java 17.
- Apache Maven.
- Entorno gráfico de escritorio para las ventanas Swing.
- Acceso a las dependencias de Maven (Gson 2.15.0 y JUnit 5.11.0, declaradas en `pom.xml`). No es necesario descargar un JAR de Gson manualmente.

## Organización del código

El código fuente está en [`ludipeques/src/main/java/Atg`](ludipeques/src/main/java/Atg).

| Componente | Responsabilidad |
| --- | --- |
| `App.java` | Punto de entrada, validación de argumentos y coordinación de entidades y canales de salida. |
| `dominio` | Entidades Producto y Cliente, atributos, constructores y getters; clase Configuracion. |
| `aplicacion` | Servicios que delegan la obtención de datos a los repositorios y RegistroTemporal para las operaciones de la sesión. |
| `infraestructura` | Interfaces de repositorio, implementaciones TXT/JSON y fábricas de repositorios. |
| `presentacion` | Consolas, ventanas Swing y formularios; `VentanaTabla` comparte las tablas de consulta y `PanelFormulario` comparte campos y botones de gestión. |

Se aplican encapsulamiento, abstracción, polimorfismo, separación y delegación de responsabilidades, Factory y reutilización de código (DRY). El objetivo es mantener una arquitectura sencilla y organizada (KISS y SRP). El precio de Producto utiliza `BigDecimal`; la cédula y el teléfono de Cliente se conservan como `String`.

## Datos de prueba

| Entidad | TXT | JSON | Registros |
| --- | --- | --- | ---: |
| Producto | `datos.txt` | `datos.json` | 5 |
| Cliente | `clientes.txt` | `clientes.json` | 10 |

## Compilación y ejecución

Después de clonar o descargar el repositorio, ingresar al directorio `ludipeques` desde su raíz:

```sh
cd ludipeques
mvn clean compile
```

La clase principal `Atg.App` está declarada en `pom.xml`. Los siguientes comandos se ejecutan desde `ludipeques` después de compilar. El argumento `VENTANA` selecciona Swing; si se omite, se utiliza la consola. `-q` reduce los mensajes informativos de Maven.

### Consola

```sh
mvn -q exec:java -Dexec.args="datos.txt"
mvn -q exec:java -Dexec.args="datos.json"
mvn -q exec:java -Dexec.args="clientes.txt"
mvn -q exec:java -Dexec.args="clientes.json"
```

### Ventanas Java Swing

```sh
mvn -q exec:java -Dexec.args="datos.txt VENTANA"
mvn -q exec:java -Dexec.args="datos.json VENTANA"
mvn -q exec:java -Dexec.args="clientes.txt VENTANA"
mvn -q exec:java -Dexec.args="clientes.json VENTANA"
```

Cerrar cada ventana antes de ejecutar el siguiente comando. Se esperan cinco productos o diez clientes, según el archivo seleccionado.

## Formularios de gestión en Swing

La ventana principal integra Productos y Clientes en dos pestañas. Cada una tiene un formulario a la izquierda y una tabla a la derecha. Los botones permiten consultar por ID, crear y actualizar un registro, borrar con confirmación y limpiar el formulario con Nuevo.

```sh
mvn -q exec:java -Dexec.args="GESTION JSON"
mvn -q exec:java -Dexec.args="GESTION TXT"
```

Para abrir un solo formulario:

```sh
mvn -q exec:java -Dexec.args="datos.json FORMULARIO"
mvn -q exec:java -Dexec.args="clientes.json FORMULARIO"
```

Los canales anteriores CONSOLA y VENTANA conservan su comportamiento. Los cambios de los formularios se mantienen **solo mientras la aplicación está abierta**: los archivos originales no se sobrescriben. Al volver a iniciar se recupera la información original del archivo seleccionado. Las tablas muestran los datos de la sesión y se actualizan tras cada acción.

### Pruebas

```sh
mvn clean test
```

Las pruebas cubren la carga TXT/JSON, consulta, registro, actualización, borrado, validación de campos y acciones básicas de la interfaz en modo sin pantalla.

## Alcance actual

La aplicación permite consultas desde TXT/JSON y gestión temporal de productos y clientes con Swing. La persistencia de cambios, los formularios de otras entidades, la presentación HTML, la integración de configuración externa y una base de datos quedan fuera de esta etapa.

Los archivos compilados, las dependencias JAR locales y la carpeta `target/` se excluyen mediante `.gitignore`.
