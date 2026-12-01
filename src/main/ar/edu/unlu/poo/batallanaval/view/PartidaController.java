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
    private Button[][] botonesRival = new Button[10][10];

    @FXML
    private Label lblProximoBarco;
    @FXML
    private Label lblTurno;

    @FXML
    private GridPane gridTableroPropio;

    @FXML
    private GridPane gridTableroEnemigo;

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
                btn.setOnAction(e -> clickBoton(f,c+1));

                botones[fila][col] = btn;
            }
        }
        for (int fila = 0; fila < filas; fila++) {
            for (int col = 0; col < columnas; col++) {
                Button btn = new Button(fila + "," + col);
                btn.setMaxSize(Double.MAX_VALUE, Double.MAX_VALUE);

                gridTableroEnemigo.add(btn, col+1, fila + 1);

                final int f = fila;
                final int c = col;
                btn.setOnAction(e -> clickBotonRival(f,c+1));

                botonesRival[fila][col] = btn;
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

        Optional<ButtonType> respuesta = alert.showAndWait();

        if (respuesta.isPresent() && respuesta.get() == horizontal) {
            this.controlador.posicionarBarco(fila, c, "HORIZONTAL");
        } else if (respuesta.isPresent() && respuesta.get() == vertical) {
            this.controlador.posicionarBarco(fila, c, "VERTICAL");
        }
    }

    private void clickBotonRival(int f, int c) {
        char fila = (char) ('A'+f);
        this.controlador.disparar(fila, c);
    }


    public void setController(Controller controlador) {
        this.controlador = controlador;
    }

    public void pintarPropio(EstadoCasilla[][] tablero) {
        for (int i = 0; i < tablero.length; i++) {
            for (int k = 0; k < tablero[i].length; k++) {
                Button btn = botones[i][k];
                EstadoCasilla estado = tablero[i][k];
                switch (estado) {
                    case AGUA -> btn.setStyle("-fx-background-color: #1e3a5f;");
                    case BARCO -> btn.setStyle("-fx-background-color: #9ca3af;");
                    case TOCADO  -> btn.setStyle("-fx-background-color: #f59e0b;");
                    case HUNDIDO -> btn.setStyle("-fx-background-color: #dc2626;");
                    default -> { }
                }
            }
        }
    }

    public void pintarRival(EstadoCasilla[][] tablero) {
        for (int i = 0; i < tablero.length; i++) {
            for (int k = 0; k < tablero[i].length; k++) {
                Button btn = botonesRival[i][k];
                EstadoCasilla estado = tablero[i][k];
                switch (estado) {
                    case AGUA -> btn.setStyle("-fx-background-color: #1e3a5f;");
                    case TOCADO -> btn.setStyle("-fx-background-color: #f59e0b;");
                    case DESCONOCIDO -> btn.setStyle("-fx-background-color: #374151;");
                    case HUNDIDO -> btn.setStyle("-fx-background-color: #dc2626;");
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

    public void comienzoPartida(){
        this.gridTableroPropio.setDisable(true);
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("COMIENZA LA BATALLA");
        alert.setContentText("Si es tu turno comienza a disparar, suerte!");
        alert.showAndWait();
        lblProximoBarco.setText("");
    }

    public void habilitarDisparo(boolean habilitar){
        this.gridTableroEnemigo.setDisable(!habilitar);
        if(habilitar){
            lblTurno.setText("ES TU TURNO");
        }else{
            lblTurno.setText("TURNO DEL RIVAL");
        }
    }
}
