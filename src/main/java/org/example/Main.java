package org.example;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage stage) {

        // Creo el GridPane, que permite colocar elementos en filas y columnas
        GridPane grid = new GridPane();

        // Espacio horizontal entre columnas
        grid.setHgap(10);

        // Espacio vertical entre filas
        grid.setVgap(10);

        // Espacio interior para que los botones no estén pegados al borde
        grid.setPadding(new Insets(20));

        // Centro el contenido de la cuadrícula
        grid.setStyle("-fx-alignment: center; -fx-background-color: #f4f4f4;");

        // Creo varios botones para colocarlos en la cuadrícula
        Button boton1 = new Button("Botón 1");
        Button boton2 = new Button("Botón 2");
        Button boton3 = new Button("Botón 3");
        Button boton4 = new Button("Botón 4");
        Button boton5 = new Button("Botón 5");
        Button boton6 = new Button("Botón 6");

        // Doy el mismo tamaño a todos los botones para que la cuadrícula se vea ordenada
        boton1.setPrefSize(100, 40);
        boton2.setPrefSize(100, 40);
        boton3.setPrefSize(100, 40);
        boton4.setPrefSize(100, 40);
        boton5.setPrefSize(100, 40);
        boton6.setPrefSize(100, 40);

        // Coloco los botones en la cuadrícula indicando columna y fila
        grid.add(boton1, 0, 0);
        grid.add(boton2, 1, 0);
        grid.add(boton3, 2, 0);

        grid.add(boton4, 0, 1);
        grid.add(boton5, 1, 1);
        grid.add(boton6, 2, 1);

        // Creo la escena principal con el GridPane
        Scene scene = new Scene(grid, 450, 250);

        // Configuro y muestro la ventana
        stage.setTitle("Ejercicio 7 - JavaFX");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}