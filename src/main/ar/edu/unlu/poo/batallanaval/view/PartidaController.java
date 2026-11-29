package main.ar.edu.unlu.poo.batallanaval.view;

import javafx.fxml.FXML;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.Window;
import main.ar.edu.unlu.poo.batallanaval.controller.Controller;
import main.ar.edu.unlu.poo.batallanaval.model.Coordenada;
import main.ar.edu.unlu.poo.batallanaval.model.EstadoCasilla;
import main.ar.edu.unlu.poo.batallanaval.model.Jugador;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Optional;

public class PartidaController {

    private Controller controlador;
    private Button[][] botones = new Button[10][10];

    @FXML
    private Label lblProximoBarco;

    @FXML
    private GridPane gridTableroPropio;

    @FXML
    private void initialize() {
        int filas = 10;
        int columnas = 10;
        for (int fila = 0; fila < filas; fila++) {
            for (int col = 0; col < columnas; col++) {
                Button btn = new Button(fila + "," + col);
                btn.setMaxSize(Double.MAX_VALUE, Double.MAX_VALUE);

                gridTableroPropio.add(btn, col+1, fila + 1);

                final int f = fila;
                final int c = col;
                btn.setOnAction(e -> clickBoton(f,c));

                botones[fila][col] = btn;
            }
        }
    }

    private void clickBoton(int f, int c) {
        char fila = (char) ('A'+f);

        ButtonType horizontal = new ButtonType("Horizontal (hacia derecha)");
        ButtonType vertical = new ButtonType("Vertical (hacia abajo)");
        ButtonType cancelar = new ButtonType("Cancelar", ButtonBar.ButtonData.CANCEL_CLOSE);

        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("ORIENTACION DEL BARCO");
        alert.setHeaderText(null);
        alert.setContentText("Hacia donde lo ubicas?");
        alert.getButtonTypes().setAll(horizontal, vertical, cancelar);

        // 3. Esperar la respuesta
        Optional<ButtonType> respuesta = alert.showAndWait();

        // 4. Según lo que eligió
        if (respuesta.isPresent() && respuesta.get() == horizontal) {
            this.controlador.posicionarBarco(fila, c + 1, "HORIZONTAL");
        } else if (respuesta.isPresent() && respuesta.get() == vertical) {
            this.controlador.posicionarBarco(fila, c + 1, "VERTICAL");
        }
    }


    public void setController(Controller controlador) {
        this.controlador = controlador;
    }

    public void mostrarTablero() {

    }

    public void deshabilitarDisparo() {
    }

    public void pintarPropio(EstadoCasilla[][] tablero) {
        for (int i = 0; i < tablero.length; i++) {
            for (int k = 0; k < tablero[i].length; k++) {
                Button btn = botones[i][k];
                EstadoCasilla estado = tablero[i][k];
                switch (estado) {
                    case AGUA -> btn.setStyle("-fx-background-color: #1e3a5f;");
                    case BARCO -> btn.setStyle("-fx-background-color: #9ca3af;");
                    default -> { }
                }
            }
        }
    }

    public void avisaProximo(String proxBarco) {
        if(proxBarco == null){
            lblProximoBarco.setText("Flota posicionada. Esperando rival.");
        }else{
            lblProximoBarco.setText("Posicionar: "+proxBarco);
        }

    }
}
