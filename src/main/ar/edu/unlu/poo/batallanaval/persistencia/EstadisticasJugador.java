package main.ar.edu.unlu.poo.batallanaval.persistencia;

import java.io.Serializable;

public class EstadisticasJugador implements Serializable {

    private final String nombre;
    private int ganadas;
    private int perdidas;

    public EstadisticasJugador(String nombre) {
        this.nombre = nombre.toUpperCase();
    }

    public void addVictoria()  {
        this.ganadas++;
    }
    public void addDerrota()   { this.perdidas++; }

    public String getNombre()   { return this.nombre; }
    public int getGanadas()     { return this.ganadas; }
    public int getPerdidas()    { return this.perdidas; }

}