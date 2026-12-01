package main.ar.edu.unlu.poo.batallanaval.controller;

import ar.edu.unlu.rmimvc.RMIMVCException;
import ar.edu.unlu.rmimvc.cliente.Cliente;
import ar.edu.unlu.rmimvc.cliente.IControladorRemoto;
import ar.edu.unlu.rmimvc.observer.IObservableRemoto;
import javafx.scene.control.Alert;
import main.ar.edu.unlu.poo.batallanaval.model.*;
import main.ar.edu.unlu.poo.batallanaval.view.IVista;

import java.rmi.RemoteException;
import java.util.List;
import java.util.Locale;

public class Controller implements IControladorRemoto {
    private IVista vista;
    private IPartida partida;
    private int jugador;

    public Controller(){
    }

    public void setVista(IVista vista) {
        this.vista = vista;
    }

    @Override
    public <T extends IObservableRemoto> void setModeloRemoto(T partida) throws RemoteException {
        this.partida = (IPartida) partida;
    }

    @Override
    public void actualizar(IObservableRemoto iObservableRemoto, Object o) throws RemoteException {
        if(this.jugador == 0){
            return;
        }
        if (o instanceof Evento evento) {
            switch (evento) {
                case JUGADOR_CONECTADO -> {
                    this.vista.mostrarSala(this.partida.getConectados());
                }
                case POSICIONAR_FLOTA -> {
                    this.vista.mostrarTablero();
                    this.refrescarTablero();
                }
                case DISPARO -> {
                    this.refrescarTablero();
                    this.vista.mostrarTableroRival(partida.getTableroRival(this.jugador), null);
                    this.vista.mostrarDisparo(partida.getUltimoDisparo());
                }
                case COMIENZO_PARTIDA -> {
                    this.vista.comienzoPartida();
                    int turno = this.partida.getTurno();
                    this.vista.turno(turno == this.jugador);
                }
                case CAMBIO_TURNO -> {
                    int turno = this.partida.getTurno();
                    this.vista.turno(turno == this.jugador);
                }
                case GANADOR -> {
                    this.refrescarTablero();
                    this.vista.mostrarTableroRival(partida.getTableroRival(this.jugador), null);
                    this.vista.turno(false);
                    String ganador = this.partida.getGanador();
                    List<String> top5 = this.partida.getTop5();
                    this.vista.mostrarGanador(ganador, top5);
                }

            }
        }
    }

     public int conectarse(String nombre, String ipCliente, String puertoCliente, String ipServidor, String puertoServidor) throws RemoteException {
        try {
            Cliente cliente = new Cliente(ipCliente, Integer.parseInt(puertoCliente.trim()),
                    ipServidor.trim(), Integer.parseInt(puertoServidor.trim()));
            cliente.iniciar(this);
        } catch (RemoteException | RMIMVCException | NumberFormatException e) {
            e.printStackTrace();
            this.vista.mostrarError(e.getMessage());
            return 0;
        }
        try{
            this.jugador = this.partida.conectarse(nombre);
            partida.confirmarIngreso(this.jugador);

        } catch (RemoteException | IllegalArgumentException e) {
            vista.mostrarError(e.getMessage());
            partida.removerObservador(this);
        }
        return this.jugador;
    }

    public void posicionarBarco(char letra, int c, String orientacion) {
        try {
            this.partida.posicionarBarco(this.jugador, new Coordenada(letra,c), orientacion);
            this.refrescarTablero();
        } catch (RemoteException | PosicionamientoIlegalException e) {
            this.vista.mostrarError(e.getMessage());
        }

    }

    private void refrescarTablero() throws RemoteException {
        this.vista.mostrarTableroPropio(this.partida.getTableroPropio(this.jugador), this.partida.getProximoBarco(this.jugador));
    }

    public void disparar(char fila, int columna){
        try{
            this.partida.disparar(this.jugador, new Coordenada(fila,columna));
        } catch (RemoteException | DisparoIlegalException | IllegalArgumentException e) {
            this.vista.mostrarError(e.getMessage());
        }

    }
}
