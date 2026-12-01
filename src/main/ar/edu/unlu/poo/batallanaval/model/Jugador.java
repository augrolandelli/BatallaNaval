package main.ar.edu.unlu.poo.batallanaval.model;

import java.io.Serializable;

public class Jugador implements Serializable {
    private String nombre;
    private Tablero tablero;
    public Jugador(String nombre){
        this.nombre = nombre;
    }

    public void addTablero(Tablero t){
        this.tablero = t;
    }

    public Tablero getTablero(){
        return this.tablero;
    }

    public String getNombre(){
        return this.nombre;
    }
}
