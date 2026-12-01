package main.ar.edu.unlu.poo.batallanaval.view;

import main.ar.edu.unlu.poo.batallanaval.controller.Controller;
import main.ar.edu.unlu.poo.batallanaval.model.EstadoCasilla;
import main.ar.edu.unlu.poo.batallanaval.model.Jugador;
import main.ar.edu.unlu.poo.batallanaval.model.Resultado;

import java.rmi.RemoteException;
import java.util.List;

public interface IVista {
    void mostrarSala(List<String> conectados);

    void mostrarError(String error);
    void mostrarTablero();

    void mostrarTableroPropio(EstadoCasilla[][] tableroPropio, String proxBarco);
    void mostrarTableroRival(EstadoCasilla[][] tableroRival, String proxBarco);
    void mostrarGanador(String nombre, List<String> top5);
    void comienzoPartida();
    void turno(boolean turno);

    void mostrarDisparo(String ultimoDisparo);
}
