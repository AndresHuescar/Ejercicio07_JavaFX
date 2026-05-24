# Ejercicio 7 - JavaFX

## Descripción

Este proyecto corresponde al ejercicio 7 del bloque BC5 de JavaFX.

El objetivo del ejercicio es crear una interfaz gráfica utilizando `GridPane` para organizar varios botones en forma de cuadrícula.

## Tecnologías utilizadas

- Java
- JavaFX
- Maven
- IntelliJ IDEA

## Funcionamiento

La aplicación muestra una ventana con seis botones organizados en una cuadrícula.

Los botones están distribuidos en dos filas y tres columnas mediante el layout `GridPane`.

## Conceptos utilizados

- `Application`: clase base para crear aplicaciones JavaFX.
- `Stage`: ventana principal de la aplicación.
- `Scene`: contenido visual de la ventana.
- `Button`: control gráfico utilizado para crear botones.
- `GridPane`: layout que permite organizar elementos en filas y columnas.
- `add`: método usado para colocar un elemento indicando columna y fila.
- `setHgap`: añade separación horizontal entre columnas.
- `setVgap`: añade separación vertical entre filas.
- `setPadding`: añade espacio interior alrededor del contenido.

## Estructura del proyecto

```text
Ejercicio07_JavaFX
 ├── pom.xml
 └── src
     └── main
         └── java
             └── org
                 └── example
                     └── Main.java
```

## Cómo ejecutar el proyecto

Para ejecutar el proyecto desde IntelliJ IDEA:

1. Abrir el proyecto en IntelliJ.
2. Sincronizar el archivo `pom.xml` con Maven.
3. Abrir el panel Maven.
4. Ejecutar:

```bash
mvn javafx:run
```

## Autor

Andrés Huéscar Fernández
