package cz.kohinator.kontrolaautobaterie;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class HelloController {

    @FXML
    private Label lblVnitrniOdporBaterie;

    @FXML
    private TextField txtNapeti1;

    @FXML
    private TextField txtNapeti2;

    @FXML
    private TextField txtProud1;

    @FXML
    private TextField txtProud2;

    @FXML
    void onBtnVypocti(ActionEvent event) {
        lblVnitrniOdporBaterie.setText("Zatím nic");
    }

}
