package com.example.creactjavafx;

import java.net.URL;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class HelloController {

    @FXML
    private ResourceBundle resources;

    @FXML
    private URL location;

    @FXML
    private Label labelForm;

    @FXML
    void initialize() {
        assert labelForm != null : "fx:id=\"labelForm\" was not injected: check your FXML com.example.creactjavafx.file 'test.fxml'.";

    }

}
