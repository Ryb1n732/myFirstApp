package com.example.myapp;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

import animations.Shake;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class HelloController {

    @FXML
    private ResourceBundle resources;

    @FXML
    private URL location;

    @FXML
    private TextField LoginField;

    @FXML
    private PasswordField PassField;

    @FXML
    private Button logInButton;

    @FXML
    private Button signUpButton;

    @FXML
    void initialize() {

        logInButton.setOnAction(event -> {
            String loginText = LoginField.getText().trim();
            String loginPass = PassField.getText().trim();

            if(!loginText.equals("") && !loginPass.equals(""))
                loginUser(loginText, loginPass);
            else
                System.out.println("Login and password is empty");
        });

        signUpButton.setOnAction(actionEvent -> {
            openNewScene("signUp.fxml");
        });

    }
    private void loginUser(String loginText, String loginPass) {
        dbHandler dbHand = new dbHandler();
        User user = new User();
        user.setUserName(loginText);
        user.setPassword(loginPass);

        if (dbHand.getUser(user)) {

            openNewScene("data.fxml");

        } else {
            Shake userLoginAnim = new Shake(LoginField);
            Shake userPassAnim = new Shake(PassField);
            userLoginAnim.playAnim();
            userPassAnim.playAnim();
        }
    }
    public void openNewScene(String window){
        signUpButton.getScene().getWindow().hide();

        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource(window));

        try {
            fxmlLoader.load();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        Parent root = fxmlLoader.getRoot();
        Stage stage = new Stage();
        stage.setScene(new Scene(root));
        stage.showAndWait();
    }
}
