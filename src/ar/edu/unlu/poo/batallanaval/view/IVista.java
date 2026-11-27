package ar.edu.unlu.poo.batallanaval.view;

import ar.edu.unlu.poo.batallanaval.controller.Controller;
import ar.edu.unlu.poo.batallanaval.model.Jugador;
import ar.edu.unlu.poo.batallanaval.model.Resultado;

public interface IVista {
    void setControlador(Controller c);
    void mostrarTablero(Jugador j);
    void mostrarIngresoJugador();
    void mostrarDisparo(Resultado r);
    void mostrarJugadorGanador(Jugador j);
    void iniciar();
    void mostrarJugadorConectado();
    void mostrarJugadorListo();
    void mostrarComienzoPartida();
}
