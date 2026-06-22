package com.gestionproduits.controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;

public class LoginController {

    @FXML
    private TextField txtUsername;

    @FXML
    private PasswordField txtPassword;

    @FXML
    private void handleLogin() {

        String username = txtUsername.getText();
        String password = txtPassword.getText();

        if ("admin".equals(username) && "admin123".equals(password)) {

            try {
                Stage stage = (Stage) txtUsername.getScene().getWindow();

                URL url = getClass().getResource("/view/produit-view.fxml");

                if (url == null) {
                    showAlert(
                            "Erreur",
                            "produit-view.fxml introuvable",
                            Alert.AlertType.ERROR
                    );
                    return;
                }

                Parent root = FXMLLoader.load(url);

                Scene scene = new Scene(root, 1100, 700);

                URL css = getClass().getResource("/view/style.css");
                if (css != null) {
                    scene.getStylesheets().add(css.toExternalForm());
                }

                stage.setScene(scene);
                stage.setTitle("Gestion Produits");
                stage.show();

            } catch (IOException e) {
                e.printStackTrace();

                showAlert(
                        "Erreur",
                        "Impossible de charger la page produit",
                        Alert.AlertType.ERROR
                );
            }

        } else {

            showAlert(
                    "Connexion échouée",
                    "Identifiant ou mot de passe incorrect",
                    Alert.AlertType.ERROR
            );
        }
    }

    private void showAlert(String title,
                           String message,
                           Alert.AlertType type) {

        Alert alert = new Alert(type);

        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);

        alert.showAndWait();
    }
}