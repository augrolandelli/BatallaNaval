package main.ar.edu.unlu.poo.batallanaval.view;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import main.ar.edu.unlu.poo.batallanaval.controller.Controller;
import main.ar.edu.unlu.poo.batallanaval.model.Jugador;

import java.util.List;

public class SalaController {
    @FXML
    private ListView<String> lstJugadores;
    @FXML
    private Button btnEmpezar;
    @FXML
    private Label lblEspera;

    private Controller controlador;

    public void setController(Controller controlador) {
        this.controlador = controlador;
    }

    public void mostrar(List<String> conectados) {
        lstJugadores.getItems().setAll(conectados);
    }

    @FXML
    private void onEmpezar() {

    }

    public void iniciar(ActionEvent actionEvent) {

    }
}
