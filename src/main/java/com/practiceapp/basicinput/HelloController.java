package com.practiceapp.basicinput;

import javafx.fxml.FXML;
import javafx.scene.control.TextField;

public class HelloController {

    @FXML
    private TextField inputField;

    private DataBaseHelper dbHelper = new DataBaseHelper();

    @FXML
    protected void onSaveButtonClick() {
        String userText = inputField.getText();

        if(userText != null && !userText.trim().isEmpty()){
            dbHelper.insertData(userText);
            inputField.clear();
            System.out.println("Saved to Database");
        } else {
            System.out.println("Empty");
        }
    }
}
