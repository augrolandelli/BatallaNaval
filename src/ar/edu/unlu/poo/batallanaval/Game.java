package ar.edu.unlu.poo.batallanaval;

import ar.edu.unlu.poo.batallanaval.controller.Controller;
import ar.edu.unlu.poo.batallanaval.model.Partida;
import ar.edu.unlu.poo.batallanaval.view.IVista;
import ar.edu.unlu.poo.batallanaval.view.VistaConsola;

public class Game {
    public static void main(String[] args){
        Partida partida = new Partida();
        IVista vista = new VistaConsola();
        Controller controller = new Controller(partida,vista);
        vista.iniciar();
    }
}
