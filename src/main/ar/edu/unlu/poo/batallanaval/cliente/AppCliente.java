package main.ar.edu.unlu.poo.batallanaval.cliente;

import javafx.application.Application;
import javafx.stage.Stage;
import main.ar.edu.unlu.poo.batallanaval.controller.Controller;
import main.ar.edu.unlu.poo.batallanaval.view.VistaGrafica;

public class AppCliente extends Application {
    @Override
    public void start(Stage stage){

        Controller controlador = new Controller();
        VistaGrafica vista = new VistaGrafica(stage, controlador);
        controlador.setVista(vista);
    }
}
