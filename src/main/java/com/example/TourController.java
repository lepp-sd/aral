package com.example;

import java.util.List;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;

public class TourController {

    @FXML 
    void initialize(){
        System.out.println("működik");
        List<String> tourList = Store.readContent();
        tourCombo.getItems().addAll(tourList);
    }

    @FXML
    private CheckBox compassCheck;

    @FXML
    private CheckBox headlightheck;

    @FXML
    private CheckBox hikingpoleCheck;

    @FXML
    private Button onClickAboutButton;

    @FXML
    private Button onClickExitButton;

    @FXML
    private Button onClickSaveButton;

    @FXML
    private TextField personField;

    @FXML
    private CheckBox raincoatCheck;

    @FXML
    private ComboBox<?> tourCombo;

}
