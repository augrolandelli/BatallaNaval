package main.ar.edu.unlu.poo.batallanaval.persistencia;

import javafx.collections.ObservableList;

import java.io.Serializable;
import java.util.*;

public class Historial implements Serializable {

    private final Map<String, EstadisticasJugador> estadisticas = new HashMap<>();

    public List<String> getTop5(){
        return estadisticas.values().stream()
                .filter(x->x.getGanadas()>0)
                .sorted(Comparator.comparingInt(EstadisticasJugador::getGanadas).reversed())
                .limit(5)
                .map(x -> x.getNombre() + " - " + x.getGanadas() + (x.getGanadas() == 1 ? " victoria" : " victorias"))
                .toList();
    }

    private EstadisticasJugador getEstadisticas(String nombre) {
        EstadisticasJugador estadisticasJugador = estadisticas.get(nombre);
        if (estadisticasJugador == null) {
            estadisticasJugador = new EstadisticasJugador(nombre);
            estadisticas.put(nombre, estadisticasJugador);
        }
        return estadisticasJugador;
    }

    public void registrarVictoria(String nombre){
        getEstadisticas(nombre).addVictoria();
    }
    public void registrarDerrota(String nombre){
        getEstadisticas(nombre).addDerrota();
    }

    public List<EstadisticasJugador> getEstadisticas(){
        return new ArrayList<>(estadisticas.values());
    }

}
