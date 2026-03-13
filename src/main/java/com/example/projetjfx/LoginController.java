package com.example.projetjfx;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.application.Platform;


public class LoginController {
    @FXML
    private Label loginText;

    @FXML
    private TextField loginField;

    @FXML
    private PasswordField passwordField;

    @FXML
    private Button loginButton;

    @FXML
    public void initialize() {
        logoutButton.setDisable(true);
    }

    private int compteur = 0;


    @FXML
    protected void onLoginButtonClick() {

        String login=loginField.getText();
        String password=passwordField.getText();


        if(!password.equals("mdp")) {
            compteur ++;
            loginText.setText("Identifiants incorrects " + compteur + "/ 3 ");
            loginText.setStyle("-fx-text-fill: red");
            logoutButton.setDisable(true);

            if (compteur >= 3) {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Erreur");
                alert.setHeaderText("Trois erreurs de connexion consécutives");
                alert.setContentText("L'application va se fermer.");
                alert.showAndWait();

                Platform.exit();

            }

        }else {
            loginText.setText("Veuillez saisir vos identifiants");
            loginText.setStyle("-fx-text-fill: black");
            loginText.setText("Hello " + login + " !");
            loginText.setStyle("-fx-text-fill: green");

            loginField.setDisable(true);
            passwordField.setDisable(true);
            loginButton.setDisable(true);
            logoutButton.setDisable(false);


            loginField.clear();
            passwordField.clear();
        }
    }

    @FXML
    private Button logoutButton;

    @FXML
    protected void onLogoutButtonClick() {
        loginText.setText("Veuillez saisir vos identifiants");
        loginText.setStyle("-fx-text-fill: black");

        loginField.clear();
        passwordField.clear();

        loginField.setDisable(false);
        passwordField.setDisable(false);
        loginButton.setDisable(false);
        logoutButton.setDisable(true);

    }



    @FXML
    private Button helloButton;

    @FXML
    private TextField nameField;
}
