package com.example.myapp;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.PasswordField;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;
import javafx.stage.Stage;

public class signUpController {

    @FXML
    private ResourceBundle resources;

    @FXML
    private URL location;

    @FXML
    private ToggleGroup Gender;

    @FXML
    private TextField LoginField;

    @FXML
    private PasswordField PassField;

    @FXML
    private Button signUpButton2;

    @FXML
    private TextField signUpCountry;

    @FXML
    private RadioButton signUpFemale;

    @FXML
    private RadioButton signUpMale;

    @FXML
    private TextField signUpName;

    @FXML
    private TextField signUpSurname;

    @FXML
    void initialize() {
        signUpButton2.setOnAction(actionEvent -> {
            signUpNewUser();
        });
    }
    private void signUpNewUser() {
        dbHandler handler = new dbHandler();

        String firstName = signUpName.getText();
        String surName = signUpSurname.getText();
        String userName = LoginField.getText();
        String password = PassField.getText();
        String gender = "";
        String location = signUpCountry.getText();

        if(signUpMale.isSelected())
            gender = "Male";
        else
            gender = "Female";
        User user = new User(firstName, surName, userName, password, gender, location);

        handler.signUpUser(user);
    }

}
