package com.adrian.CRUDReservas.main;

import com.adrian.CRUDReservas.dao.Conexion;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class Main extends Application {

    @Override
    public void start(Stage primaryStage) {
        try {
            // 1. Cargamos el archivo FXML.
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/Inicio.fxml"));
            Parent root = loader.load();

            // 2. Creamos la Escena (el contenido de la ventana)
            Scene scene = new Scene(root);

            // 3. Configuramos el Escenario (la ventana en sí)
            primaryStage.setTitle("Sistema de Gestión de Reservas");
            primaryStage.setScene(scene);

            // 4. Mostramos la ventana
            primaryStage.show();

        } catch (IOException e) {
            System.err.println("ERROR: No se pudo cargar el archivo Inicio.fxml");
            System.err.println("Ruta intentada: src/main/resources/Inicio.fxml");
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        // Primero probamos la conexión a la base de datos
        System.out.println("--- Probando conexión a la Base de Datos ---");
        if (Conexion.conectar() != null) {
            System.out.println("BD lista. Arrancando interfaz gráfica...");

            // Lanzamos la aplicación JavaFX
            launch(args);
        } else {
            System.err.println("Error crítico: No se pudo conectar a la BD. La aplicación no se iniciará.");
        }
    }
}
