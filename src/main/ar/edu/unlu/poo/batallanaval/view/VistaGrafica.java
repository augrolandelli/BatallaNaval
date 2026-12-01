package main.ar.edu.unlu.poo.batallanaval.view;

import javafx.application.Platform;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.stage.Stage;
import main.ar.edu.unlu.poo.batallanaval.controller.Controller;
import main.ar.edu.unlu.poo.batallanaval.model.EstadoCasilla;
import main.ar.edu.unlu.poo.batallanaval.model.Jugador;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.rmi.RemoteException;
import java.util.List;

public class VistaGrafica implements IVista{
    private final Stage stage;
    private final Controller controlador;
    private PartidaController juego;

    public VistaGrafica(Stage stage, Controller controlador) {
        this.stage = stage;
        this.controlador = controlador;
        IngresoController ingreso = cargar("/ingreso.fxml");
        ingreso.setController(controlador);
    }

    private <T> T cargar(String rutaFxml) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(rutaFxml));
            Parent raiz = loader.load();
            stage.setScene(new Scene(raiz));
            stage.show();
            return loader.getController();
        } catch (IOException e) {
            throw new UncheckedIOException("No se pudo cargar " + rutaFxml, e);
        }
    }

    @Override
    public void mostrarSala(List<String> conectados) {
        Platform.runLater(() -> {
            stage.setTitle("BATALLA NAVAL");
            SalaController sala = cargar("/sala.fxml");
            sala.mostrar(conectados);
        });
    }

    @Override
    public void mostrarTablero() {
        Platform.runLater(() -> {
            stage.setTitle("BATALLA NAVAL");
            this.juego = cargar("/juego.fxml");
            this.juego.setController(controlador);
        });
    }

    @Override
    public void mostrarTableroPropio(EstadoCasilla[][] tableroPropio, String proxBarco) {
        Platform.runLater(() -> {
            stage.setTitle("BATALLA NAVAL");
            this.juego.pintarPropio(tableroPropio);
            this.juego.avisaProximo(proxBarco);
        });
    }

    @Override
    public void mostrarTableroRival(EstadoCasilla[][] tableroRival, String proxBarco) {
        Platform.runLater(() -> {
            stage.setTitle("BATALLA NAVAL");
            this.juego.pintarRival(tableroRival);
            this.juego.avisaProximo(proxBarco);
        });
    }

    @Override
    public void mostrarGanador(String nombre, List<String> top5) {
        Platform.runLater(() -> {
            stage.setTitle("BATALLA NAVAL");
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("HAY UN GANADOR");

            StringBuilder texto = new StringBuilder();
            texto.append(nombre).append(" ganó la partida!\n\n");
            texto.append("===TOP 5===\n");

            for (int i = 0; i < top5.size(); i++) {
                texto.append(i + 1).append(". ").append(top5.get(i)).append("\n");
            }
            alert.setContentText(texto.toString());
            alert.showAndWait();
        });
    }

    @Override
    public void comienzoPartida() {
        Platform.runLater(() -> {
            this.juego.comienzoPartida();
        });

    }

    @Override
    public void turno(boolean turno) {
        Platform.runLater(() -> {
            this.juego.habilitarDisparo(turno);
        });

    }

    @Override
    public void mostrarDisparo(String ultimoDisparo) {
        Platform.runLater(() -> {
            this.juego.avisaProximo(ultimoDisparo);
        });
    }

    @Override
    public void mostrarError(String error) {
        Platform.runLater(() -> {
            stage.setTitle("BATALLA NAVAL - ERROR");
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("error");
            alert.setHeaderText(null);
            alert.setContentText(error);
            alert.showAndWait();
        });
    }
}
