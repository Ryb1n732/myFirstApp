package com.example.myapp;

import java.net.URL;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.scene.image.ImageView;

public class dataController {

    @FXML
    private ResourceBundle resources;

    @FXML
    private URL location;

    @FXML
    private ImageView imgButton;

    @FXML
    void initialize() {
        assert imgButton != null : "fx:id=\"imgButton\" was not injected: check your FXML file 'data.fxml'.";


    }

}
