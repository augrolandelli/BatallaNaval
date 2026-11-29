package main.ar.edu.unlu.poo.batallanaval.view;

import javafx.fxml.FXML;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.Window;
import main.ar.edu.unlu.poo.batallanaval.controller.Controller;
import main.ar.edu.unlu.poo.batallanaval.model.Jugador;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Optional;

public class PartidaController {

    private Controller controlador;

    @FXML
    private void initialize() {

    }

    public void setController(Controller controlador) {
        this.controlador = controlador;
    }

    public void mostrarTablero() {

    }

    public void deshabilitarDisparo() {
    }
}
