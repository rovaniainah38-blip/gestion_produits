package com.gestionproduits;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;

public class MainApp extends Application {
    @Override
    public void start(Stage stage) throws IOException {

        URL fxmlLocation = getClass().getResource("/view/produit-view.fxml");
        if (fxmlLocation == null) {
            System.err.println("ERREUR : Fichier produit-view.fxml introuvable !");
            return;
        }

        FXMLLoader fxmlLoader = new FXMLLoader(fxmlLocation);
        Parent root = fxmlLoader.load();


        root.getStyleClass().addAll("app-root", "dash-root", "light");


        Scene scene = new Scene(root, 1100, 700);

        if (getClass().getResource("/view/style.css") != null) {
            scene.getStylesheets().add(getClass().getResource("/view/style.css").toExternalForm());
        }

        stage.setTitle("Système de Gestion des Produits — Tableaux de Bord");
        stage.setScene(scene);
        stage.setMinWidth(1000);
        stage.setMinHeight(680);
        stage.setResizable(true);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}