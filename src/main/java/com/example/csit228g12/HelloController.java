package com.example.csit228g12;

import javafx.fxml.FXML;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;

public class HelloController {

    private final String ORIGINAL_TEXT = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";

    @FXML private Label textLabel;
    @FXML private CheckBox vowelCheckbox;
    @FXML private CheckBox consonantCheckbox;
    @FXML private CheckBox numberCheckbox;

    @FXML
    protected void onRemoveButtonClick() {
        String currentText = ORIGINAL_TEXT;

        if (vowelCheckbox.isSelected()) {
            currentText = currentText.replaceAll("(?i)[AEIOU]", "");
        }
        if (consonantCheckbox.isSelected()) {
            currentText = currentText.replaceAll("(?i)[BCDFGHJKLMNPQRSTVWXYZ]", "");
        }
        if (numberCheckbox.isSelected()) {
            currentText = currentText.replaceAll("[0-9]", "");
        }

        textLabel.setText(currentText);
    }

    @FXML
    protected void onRestoreButtonClick() {
        textLabel.setText(ORIGINAL_TEXT);
        vowelCheckbox.setSelected(false);
        consonantCheckbox.setSelected(false);
        numberCheckbox.setSelected(false);
    }
}