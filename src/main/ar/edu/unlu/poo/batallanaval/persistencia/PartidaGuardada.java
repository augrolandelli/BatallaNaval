package main.ar.edu.unlu.poo.batallanaval.persistencia;

import main.ar.edu.unlu.poo.batallanaval.model.Estado;
import main.ar.edu.unlu.poo.batallanaval.model.Jugador;

import java.io.Serializable;

public class PartidaGuardada implements Serializable {
    private Jugador jugador1;
    private Jugador jugador2;
    private Estado estado;
    private int turno;
    private String ultimoDisparo;

    public PartidaGuardada(Jugador jug1, Jugador jug2, Estado est, int tur, String ultDisp){
        this.jugador1 = jug1;
        this.jugador2 = jug2;
        this.estado = est;
        this.turno = tur;
        this.ultimoDisparo = ultDisp;
    }

    public Jugador getJugador1(){
        return  this.jugador1;
    }
    public Jugador getJugador2(){
        return  this.jugador2;
    }
    public Estado getEstado(){
        return  this.estado;
    }
    public int getTurno(){
        return  this.turno;
    }public String getUltimoDisparo(){
        return  this.ultimoDisparo;
    }
}
