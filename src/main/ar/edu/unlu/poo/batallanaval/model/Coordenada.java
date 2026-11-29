package main.ar.edu.unlu.poo.batallanaval.model;

import java.io.Serializable;
import java.util.Objects;

public class Coordenada implements Serializable {
    private char fila;
    private int columna;

    public Coordenada(char fila, int columna){
        this.fila = fila;
        this.columna = columna;
    }

    public char getFila(){
        return fila;
    }
    public int getColumna(){
        return columna;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Coordenada c = (Coordenada) o;
        return Objects.equals(fila, ((Coordenada) o).getFila()) &&
                Objects.equals(columna, ((Coordenada) o).getColumna());
    }

    @Override
    public int hashCode() {
        return Objects.hash(fila, columna);
    }
}
