package main.ar.edu.unlu.poo.batallanaval.view;

import main.ar.edu.unlu.poo.batallanaval.controller.Controller;
import main.ar.edu.unlu.poo.batallanaval.model.EstadoCasilla;
import main.ar.edu.unlu.poo.batallanaval.model.Jugador;
import main.ar.edu.unlu.poo.batallanaval.model.Resultado;

import java.rmi.RemoteException;
import java.util.List;

public interface IVista {
    /*
    void setControlador(Controller c);
    void mostrarTablero(Jugador j);
    void mostrarIngresoJugador();
    void mostrarDisparo(Resultado r);
    void mostrarJugadorGanador(Jugador j);
    void iniciar();
    void mostrarJugadorConectado();
    void mostrarJugadorListo();
    void mostrarComienzoPartida();
*/
    void mostrarSala(List<String> conectados);

    void mostrarError(String error);
    void mostrarTablero();

    void mostrarTableroPropio(EstadoCasilla[][] tableroPropio, String proxBarco);
}
