package main.ar.edu.unlu.poo.batallanaval;

import main.ar.edu.unlu.poo.batallanaval.controller.Controller;
import main.ar.edu.unlu.poo.batallanaval.model.Partida;
import main.ar.edu.unlu.poo.batallanaval.view.IVista;
import main.ar.edu.unlu.poo.batallanaval.view.VistaConsola;

public class Game {
    public static void main(String[] args){
        Partida partida = new Partida();
        IVista vista = new VistaConsola();
        Controller controller = new Controller();
    }
}
