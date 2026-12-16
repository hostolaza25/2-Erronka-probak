
package eus.liburutegia.controller;

import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.Slider;
import javafx.scene.control.TextField;

public class BilaketaKontroller {

    @FXML
    private TextField testuaField;

    @FXML
    private ComboBox<String> generoaCombo;

    @FXML
    private Slider urteaSlider;

    @FXML
    private Label urteaLabel;

    @FXML
    private RadioButton papereanRadio;

    @FXML
    private RadioButton digitalaRadio;

    @FXML
    private CheckBox eskuragarriCheck;

    @FXML
    private Label emaitzaLabel;

    @FXML
    public void initialize() {
        generoaCombo.getItems().addAll(
                "Guztiak",
                "Eleberria",
                "Poesia",
                "Fantasia",
                "Misterioa",
                "Zientzia fikzioa"
        );

        generoaCombo.setValue("Guztiak");

        urteaSlider.setMin(1900);
        urteaSlider.setMax(2026);
        urteaSlider.setValue(2000);

        urteaLabel.setText("2000");

        urteaSlider.valueProperty().addListener(
                (obs, oldValue, newValue) ->
                        urteaLabel.setText(String.valueOf(newValue.intValue()))
        );
    }

    @FXML
    private void bilatu() {
        String testua = testuaField.getText();
        String generoa = generoaCombo.getValue();
        int urtea = (int) urteaSlider.getValue();

        String formatua = "Guztiak";

        if (papereanRadio.isSelected()) {
            formatua = "Paperean";
        } else if (digitalaRadio.isSelected()) {
            formatua = "Digitala";
        }

        String eskuragarri = eskuragarriCheck.isSelected() ? "Bai" : "Ez";

        emaitzaLabel.setText(
                "Bilatzen: \"" + testua + "\" | " +
                        generoa + " | " + urtea + "-tik aurrera | " +
                        formatua + " | Eskuragarri: " + eskuragarri
        );
    }

    @FXML
    private void garbitu() {
        testuaField.clear();
        generoaCombo.setValue("Guztiak");
        urteaSlider.setValue(2000);
        papereanRadio.setSelected(false);
        digitalaRadio.setSelected(false);
        eskuragarriCheck.setSelected(false);
        emaitzaLabel.setText("");
    }
}
