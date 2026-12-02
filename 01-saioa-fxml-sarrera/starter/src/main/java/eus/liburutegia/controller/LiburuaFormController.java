package eus.liburutegia.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class LiburuaFormController {
    @FXML private TextField izenburuaField;
    @FXML private TextField egileaField;
    @FXML private TextField urteaField;
    @FXML private Label gordeMezua;

    @FXML
    private void gorde() {
        gordeMezua.setText( "Gordeta: " + izenburuaField.getText()
                + " (" + egileaField.getText() + ", " + urteaField.getText() + ")");

    }
}
