package ar.edu.unlu.poo.batallanaval.controller;

import ar.edu.unlu.poo.batallanaval.model.*;
import ar.edu.unlu.poo.batallanaval.observer.IObserver;
import ar.edu.unlu.poo.batallanaval.view.IVista;

import java.util.Locale;

public class Controller implements IObserver {
    private IVista vista;
    private final Partida partida;
    private Jugador jugador;

    public Controller(Partida p, IVista vista){
        this.vista = vista;
        this.partida = p;
        vista.setControlador(this);
        this.partida.addObserver(this);
    }

    @Override
    public void update(Object event) {
        switch ((Evento) event){
            case Evento.DISPARO:
                this.vista.mostrarDisparo(this.partida.getUltimoResultado());
                break;
            case Evento.GANADOR:
                this.vista.mostrarJugadorGanador(this.partida.getGanador());
                break;
            case Evento.JUGADOR_CONECTADO:
                this.vista.mostrarJugadorConectado();
                break;
            case Evento.JUGADOR_LISTO:
                this.vista.mostrarJugadorListo();
                break;
            case Evento.COMIENZO_PARTIDA:
                this.vista.mostrarComienzoPartida();
                break;
        }
    }

    public void conectarJugador(String nombre){
        this.partida.setJugador(nombre);
    }

    public boolean hayGanador(){
        if(this.partida.getGanador()==null){
            return false;
        }
        return true;
    }

    public void disparar(char fila, int columna){
        this.partida.disparar(new Coordenada(fila,columna));
    }

    public String jugadorActual(){
        return this.partida.getJugadorActual().getNombre();
    }

    public String proximoBarco(int jugador){
        Jugador j = this.partida.getJugador(jugador);
        Barco b = this.partida.getProximoBarco(j);
        return "Posicionar '" + b.getNombre() +"' (" + b.getLugares() + ")";
    }

    public boolean faltanPosicionarBarcos(int jugador){
        Jugador j = this.partida.getJugador(jugador);
        if(this.partida.getProximoBarco(j)==null){
            return false;
        }else{
            return true;
        }
    }

    public void posicionarBarco(int jugador, char fila, int columna, String orientacion){
        Jugador j = this.partida.getJugador(jugador);
        orientacion = orientacion.toUpperCase(Locale.ROOT);
        this.partida.posicionarBarco(j,new Coordenada(fila,columna),orientacion);
    }

}
