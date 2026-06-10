# Como usar este proyecto en Eclipse

## 1. Requisitos

- Java JDK 21 instalado.
- Eclipse IDE for Enterprise Java and Web Developers.
- Maven instalado o soporte Maven activado en Eclipse.

## 2. Importar el proyecto

1. Abre Eclipse.
2. Pulsa `File > Import`.
3. Elige `Maven > Existing Maven Projects`.
4. Selecciona la carpeta `helpdesk-lite-api`.
5. Pulsa `Finish`.
6. Espera a que Eclipse descargue las dependencias.

## 3. Ejecutar la aplicacion

1. Abre la clase:

```text
src/main/java/com/portfolio/helpdesk/HelpdeskLiteApiApplication.java
```

2. Clic derecho sobre el archivo.
3. Pulsa `Run As > Java Application`.

## 4. Probar Swagger

Abre en el navegador:

```text
http://localhost:8080/swagger-ui/index.html
```

## 5. Ver la base de datos H2

Abre:

```text
http://localhost:8080/h2-console
```

Usa estos datos:

```text
JDBC URL: jdbc:h2:mem:helpdeskdb
User Name: sa
Password: dejar vacio
```

## 6. Capturas recomendadas para entregar o subir al portfolio

1. Proyecto abierto en Eclipse.
2. Swagger con los endpoints visibles.
3. POST creando una incidencia.
4. GET listando incidencias.
5. H2 Console con la tabla `TICKETS`.
