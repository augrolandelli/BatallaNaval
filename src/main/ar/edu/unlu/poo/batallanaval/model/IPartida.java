package main.ar.edu.unlu.poo.batallanaval.model;

import ar.edu.unlu.rmimvc.observer.IObservableRemoto;

import java.rmi.RemoteException;
import java.util.List;

public interface IPartida extends IObservableRemoto {
    int conectarse(String nombre) throws RemoteException;
    List<String> getConectados() throws RemoteException;
    void posicionarBarco(int j, Coordenada desde, String o) throws RemoteException;
}
