package main.ar.edu.unlu.poo.batallanaval.model;

import ar.edu.unlu.rmimvc.observer.ObservableRemoto;
import main.ar.edu.unlu.poo.batallanaval.persistencia.Historial;
import main.ar.edu.unlu.poo.batallanaval.persistencia.PartidaGuardada;
import main.ar.edu.unlu.poo.batallanaval.persistencia.Persistencia;

import java.io.IOException;
import java.rmi.RemoteException;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Partida extends ObservableRemoto implements IPartida {
    private Jugador jugador1;
    private Jugador jugador2;
    private Estado estado;
    private Jugador jugadorActual;
    private String ultimoDisparo;
    private Jugador ganador;
    private List<String> conectados;
    private Historial historial;
    private boolean reanudando;

    public Partida(boolean reanudar){
        this.estado = Estado.ESPERANDO_JUGADORES;
        conectados = new ArrayList<>();

        if(Persistencia.existeArchivo("historial.dat")){
            try{
                this.historial = (Historial) Persistencia.recuperar("historial.dat");
            }catch(IOException | ClassNotFoundException e){
                this.historial = new Historial();
                System.out.println(e.getMessage());
            }
        }else{
            this.historial = new Historial();
        }

        if (reanudar && Persistencia.existeArchivo("partida.dat")) {
            try {
                PartidaGuardada pg = (PartidaGuardada) Persistencia.recuperar("partida.dat");
                this.jugador1 = pg.getJugador1();
                this.jugador2 = pg.getJugador2();
                this.estado = pg.getEstado();
                this.ultimoDisparo = pg.getUltimoDisparo();
                if (pg.getTurno() == 1) this.jugadorActual = jugador1;
                else if (pg.getTurno() == 2) this.jugadorActual = jugador2;
                this.reanudando = true;
            } catch (IOException | ClassNotFoundException e) {
                System.err.println("No se pudo recuperar la partida, arranca una nueva");
            }
        } else {
            Persistencia.borrar("partida.dat");
        }
    }

    private void guardarPartida(){
        try{
            Persistencia.guardar(new PartidaGuardada(this.jugador1, this.jugador2, this.estado, this.getTurno(), this.ultimoDisparo), "partida.dat");
        } catch (IOException e) {
            System.err.println("No se pudo guardar la partida" + e.getMessage());
        }
    }

    @Override
    public synchronized void posicionarBarco(int jugador, Coordenada desde, String o) throws RemoteException {
        Orientacion orientacion;
        if(o.equals("VERTICAL")){
            orientacion = Orientacion.VERTICAL;
        }else if(o.equals("HORIZONTAL")){
            orientacion = Orientacion.HORIZONTAL;
        }else{
            throw new PosicionamientoIlegalException("NO existe esa orientacion para posicionar le barco, solo HORIZONTAL o VERTICAL");
        }
        if(this.estado != Estado.POSICIONANDO_FLOTA){
            throw new PosicionamientoIlegalException("No se puede mover los barcos en esta instancia");
        }
        Jugador j = this.getJugador(jugador);
        Barco b = j.getTablero().getProximoBarcoSinPosicionar();
        if(b==null){
            throw new PosicionamientoIlegalException("No shay barcos a posicionar.");
        }
        j.getTablero().posicionarBarco(b, desde, orientacion);
        if(j.getTablero().getProximoBarcoSinPosicionar()==null){
            notificarObservadores(Evento.JUGADOR_LISTO);
            if(getRival(j)!=null){
                if(getRival(j).getTablero().getProximoBarcoSinPosicionar()==null){
                    iniciar();
                    guardarPartida();
                }
            }
        }
    }

    @Override
    public String getProximoBarco(int numero){
        Jugador j = getJugador(numero);
        Barco b = j.getTablero().getProximoBarcoSinPosicionar();
        if(b==null){
            return null;
        }
        return b.getNombre() + "(" + b.getLugares() + ")";

    }

    private Jugador getJugador(int numero){
        if(numero == 1){
            return this.jugador1;
        }else if(numero == 2){
            return this.jugador2;
        }else{
            throw new IllegalArgumentException("No existe un jugador con ese numero");
        }
    }

    @Override
    public synchronized void disparar(int numero, Coordenada c) throws RemoteException {
        if(!this.estado.equals(Estado.EN_CURSO)){
            throw new DisparoIlegalException("No se puede disparar, la partida no esta en curso");
        }
        if(numero != getTurno()){
            throw new DisparoIlegalException("No es tu turno");
        }
        Tablero rival = this.getRival(jugadorActual).getTablero();
        Resultado disparo = rival.disparar(c);
        this.ultimoDisparo = jugadorActual.getNombre() + " disparo a " + c.getFila() + c.getColumna() + ": " + disparo;

        if(rival.todosHundidos()){
            this.ganador = this.jugadorActual;
            this.estado = Estado.TERMINADA;
            historial.registrarVictoria(this.ganador.getNombre());
            historial.registrarDerrota(this.getRival(this.ganador).getNombre());
            try{
                Persistencia.guardar(historial, "historial.dat");
                Persistencia.borrar("partida.dat");
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
            this.notificarObservadores(Evento.GANADOR);
        }else if (disparo == Resultado.REPETIDO) {
            guardarPartida();
            this.notificarObservadores(Evento.DISPARO);

        }else{
            this.jugadorActual = this.getRival(jugadorActual);
            guardarPartida();
            this.notificarObservadores(Evento.DISPARO);
            this.notificarObservadores(Evento.CAMBIO_TURNO);

        }
    }

    @Override
    public List<String> getTop5(){
        return this.historial.getTop5();
    }

    @Override
    public String getUltimoDisparo() throws RemoteException {
        return this.ultimoDisparo;
    }

    @Override
    public EstadoCasilla[][] getTableroRival(int numero) throws RemoteException{
        Jugador jugador = getJugador(numero);
        Jugador j = getRival(jugador);
        Tablero t = j.getTablero();
        EstadoCasilla[][] ec = new EstadoCasilla[t.getFilas()][t.getColumnas()];
        for (Coordenada c : t.getCoordenadas()) {
            int fila = c.getFila() - 'A';
            int columna = c.getColumna() - 1;
            if (!t.fueDisparada(c)) {
                ec[fila][columna] = EstadoCasilla.DESCONOCIDO;
            } else if( t.fueDisparada(c) && t.getBarcoEn(c)==null) {
                ec[fila][columna] = EstadoCasilla.AGUA;
            }else if( t.fueDisparada(c) && t.getBarcoEn(c)!=null && t.getBarcoEn(c).isHundido()) {
                ec[fila][columna] = EstadoCasilla.HUNDIDO;
            }else if( t.fueDisparada(c) && t.getBarcoEn(c)!=null && !t.getBarcoEn(c).isHundido()) {
                ec[fila][columna] = EstadoCasilla.TOCADO;
            }
        }
        return ec;
    }

    private void iniciar() throws RemoteException {
        //elejir al azar quie arranca
        int arranca = alAzar();
        this.estado = Estado.EN_CURSO;
        if(arranca == 1){
            this.jugadorActual = jugador1;
        }else{
            this.jugadorActual = jugador2;
        }
        notificarObservadores(Evento.COMIENZO_PARTIDA);
    }

    private int alAzar(){
        Random rand = new Random();
        return rand.nextBoolean() ? 1 : 2;
    }

    private Jugador getRival(Jugador j){
        if(j.equals(jugador1)){
            return jugador2;
        }else{
            return jugador1;
        }
    }

    @Override
    public String getGanador(){
        return this.ganador.getNombre();
    }

    @Override
    public synchronized int conectarse(String nombre) throws RemoteException {
        if (reanudando) {
            if (nombre.equalsIgnoreCase(jugador1.getNombre()) && !conectados.contains(jugador1.getNombre())) {
                conectados.add(jugador1.getNombre());
                return 1;
            }
            if (nombre.equalsIgnoreCase(jugador2.getNombre()) && !conectados.contains(jugador2.getNombre())) {
                conectados.add(jugador2.getNombre());
                return 2;
            }
            throw new IllegalArgumentException("Hay una partida guardada entre "
                    + jugador1.getNombre() + " y " + jugador2.getNombre());
        }
        Tablero t = new Tablero(10, 10);
        Jugador j = new Jugador(nombre);
        int jugador;
        j.addTablero(t);
        if(this.jugador1!=null && this.jugador2 != null){
            throw new IllegalArgumentException("Ya se ingresaron los dos jugadores");
        }else if(this.jugador1 ==null){
            this.jugador1 = j;
            jugador = 1;
            this.conectados.add(j.getNombre());
        }else {
            this.conectados.add(j.getNombre());
            this.jugador2 = j;
            jugador = 2;
        }
        return jugador;
    }


    @Override
    public List<String> getConectados() throws RemoteException {
        return List.copyOf(this.conectados);
    }

    @Override
    public EstadoCasilla[][] getTableroPropio(int jugador) throws RemoteException {
        Jugador j = getJugador(jugador);
        Tablero t = j.getTablero();
        EstadoCasilla[][] ec = new EstadoCasilla[t.getFilas()][t.getColumnas()];
        for (Coordenada c : t.getCoordenadas()) {
            int fila = c.getFila() - 'A';
            int columna = c.getColumna() - 1;
            if (t.getBarcoEn(c) == null) {
                ec[fila][columna] = EstadoCasilla.AGUA;
            }else if (t.fueDisparada(c) && t.getBarcoEn(c).isHundido()) {
                ec[fila][columna] = EstadoCasilla.HUNDIDO;
            }else if (t.fueDisparada(c) && !t.getBarcoEn(c).isHundido()) {
                ec[fila][columna] = EstadoCasilla.TOCADO;
            } else {
                ec[fila][columna] = EstadoCasilla.BARCO;
            }
        }
        return ec;
    }

    @Override
    public synchronized void confirmarIngreso(int numero) throws RemoteException {
        if (reanudando) {
            notificarObservadores(Evento.JUGADOR_CONECTADO);
            if (conectados.size() == 2) {
                reanudando = false;
                notificarObservadores(Evento.POSICIONAR_FLOTA);
                if (estado == Estado.EN_CURSO) {
                    notificarObservadores(Evento.COMIENZO_PARTIDA);
                    notificarObservadores(Evento.DISPARO);
                }
            }
            return;
        }
        if(this.estado!=Estado.ESPERANDO_JUGADORES){
            return;
        }
        this.notificarObservadores(Evento.JUGADOR_CONECTADO);
        if(this.jugador2!=null){
            this.estado = Estado.POSICIONANDO_FLOTA;
            this.notificarObservadores(Evento.POSICIONAR_FLOTA);
        }

    }

    @Override
    public int getTurno() throws RemoteException{
        if(jugadorActual == null){
            return 0;
        }
        if(jugadorActual.equals(jugador1)){
            return 1;
        }else{
            return 2;
        }
    }
}
