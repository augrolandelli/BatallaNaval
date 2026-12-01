package main.ar.edu.unlu.poo.batallanaval.model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Barco implements Serializable {
    private String nombre;
    private int lugares;
    private boolean hundido;
    private List<Coordenada> ubicacion;
    private List<Coordenada> danio;
    private boolean posicionado;

    public Barco(String nombre, int lugares){
        this.nombre = nombre;
        this.lugares = lugares;
        this.hundido = false;
        ubicacion = new ArrayList<>();
        danio = new ArrayList<>();
        posicionado = false;
    }

    public void establecerPosicion(List<Coordenada> coordenadas){
        ubicacion.addAll(coordenadas);
        this.posicionado = true;
    }

    public int getLugares(){
        return lugares;
    }

    public List<Coordenada> getUbicacion(){
        return List.copyOf(this.ubicacion);
    }

    public boolean isHundido(){
        return this.hundido;
    }

    public void agregarDanio(Coordenada c){
        this.danio.add(c);
        /* es mas costoso este metodo
        if(this.danio.containsAll(this.ubicacion)){
            this.hundido = true;
        }
        */
        if(this.danio.size() == lugares){
            this.hundido = true;
        }
    }

    public String getNombre(){
        return this.nombre;
    }

    public boolean esPosicionado(){
        return this.posicionado;
    }
}
