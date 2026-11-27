package ar.edu.unlu.poo.batallanaval.model;

import ar.edu.unlu.poo.batallanaval.observer.Observable;

import java.util.Locale;
import java.util.Random;

public class Partida extends Observable {
    private Jugador jugador1;
    private Jugador jugador2;
    private boolean jugando;
    private boolean termino;
    private Jugador jugadorActual;
    private Resultado ultimoResultado;
    private Jugador ganador;

    public Partida(){
        jugando = false;
        termino = false;
    }

    public void setJugador(String nombre){
        Tablero t = new Tablero(10, 10);
        Jugador j = new Jugador(nombre);
        if(this.jugador1!=null && this.jugador2 != null){
            throw new IllegalArgumentException("Ya se ingresaron los dos jugadores");
        }else if(this.jugador1 ==null){
            this.jugador1 = j;
        }else {
            this.jugador2 = j;
        }
        j.addTablero(t);
        this.jugadorActual = j;
        notifyObservers(Evento.JUGADOR_CONECTADO);
    }

    public void posicionarBarco(Jugador j, Coordenada desde, String o){
        Orientacion orientacion;
        if(o.equals("VERTICAL")){
            orientacion = Orientacion.VERTICAL;
        }else if(o.equals("HORIZONTAL")){
            orientacion = Orientacion.HORIZONTAL;
        }else{
            throw new PosicionamientoIlegalException("NO existe esa orientacion para posicionar le barco, solo HORIZONTAL o VERTICAL");
        }
        if(this.jugando){
            throw new PosicionamientoIlegalException("No se puede mover los barcos una vez arrancada la partida");
        }
        Barco b = j.getTablero().getProximoBarcoSinPosicionar();
        if(b==null){
            throw new PosicionamientoIlegalException("No shay barcos a posicionar.");
        }
        j.getTablero().posicionarBarco(b, desde, orientacion);
        if(j.getTablero().getProximoBarcoSinPosicionar()==null){
            notifyObservers(Evento.JUGADOR_LISTO);
            if(getRival(j)!=null){
                if(getRival(j).getTablero().getProximoBarcoSinPosicionar()==null){
                    iniciar();
                }
            }
        }
    }

    public Jugador getJugador(int numero){
        if(numero == 1){
            return this.jugador1;
        }else if(numero == 2){
            return this.jugador2;
        }else{
            throw new IllegalArgumentException("No existe un jugador con ese numero");
        }
    }

    public Barco getProximoBarco(Jugador j){
        return j.getTablero().getProximoBarcoSinPosicionar();
    }

    public void disparar(Coordenada c){
        if(!jugando){
            throw new IllegalArgumentException("No se puede disparar, la partida ya termino");
        }
        Tablero rival = this.getRival(jugadorActual).getTablero();
        Resultado disparo = rival.disparar(c);
        this.ultimoResultado = disparo;

        if(rival.todosHundidos()){
            this.ganador = this.jugadorActual;
            this.jugando = false;
            this.termino = true;
            this.notifyObservers(Evento.GANADOR);
        }else if (disparo == Resultado.REPETIDO) {
            this.notifyObservers(Evento.DISPARO);
        }else{
            this.jugadorActual = this.getRival(jugadorActual);
            this.notifyObservers(Evento.DISPARO);
            this.notifyObservers(Evento.CAMBIO_TURNO);
        }
    }

    public void iniciar(){
        //elejir al azar quie arranca
        int arranca = alAzar();
        this.jugando = true;
        if(arranca == 1){
            this.jugadorActual = jugador1;
        }else{
            this.jugadorActual = jugador2;
        }
        notifyObservers(Evento.COMIENZO_PARTIDA);
    }

    private int alAzar(){
        Random rand = new Random();
        return rand.nextBoolean() ? 1 : 2;
    }

    public Jugador getJugadorActual(){
        return this.jugadorActual;
    }

    public Jugador getRival(Jugador j){
        if(j.equals(jugador1)){
            return jugador2;
        }else{
            return jugador1;
        }
    }

    public Resultado getUltimoResultado(){
        return this.ultimoResultado;
    }

    public Jugador getGanador(){
        return this.ganador;
    }

    public Jugador getJugador1(){
        return this.jugador1;
    }
    public Jugador getJugador2(){
        return this.jugador2;
    }

}
