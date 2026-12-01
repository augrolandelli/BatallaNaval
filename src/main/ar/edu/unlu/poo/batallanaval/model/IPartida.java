package main.ar.edu.unlu.poo.batallanaval.model;

import ar.edu.unlu.rmimvc.observer.IObservableRemoto;

import java.rmi.RemoteException;
import java.util.List;

public interface IPartida extends IObservableRemoto {
    int conectarse(String nombre) throws RemoteException;
    List<String> getConectados() throws RemoteException;
    void posicionarBarco(int j, Coordenada desde, String o) throws RemoteException;
    String getProximoBarco(int numero) throws RemoteException;
    EstadoCasilla[][] getTableroPropio(int jugador) throws RemoteException;
    void confirmarIngreso(int numero) throws RemoteException;
    int getTurno()throws RemoteException;
    void disparar(int numero, Coordenada c) throws RemoteException;
    EstadoCasilla[][] getTableroRival(int numero)throws RemoteException;
    String getGanador()throws RemoteException;
    List<String> getTop5()throws RemoteException;
    String getUltimoDisparo() throws RemoteException;
}
