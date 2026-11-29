package main.ar.edu.unlu.poo.batallanaval.servidor;

import ar.edu.unlu.rmimvc.RMIMVCException;
import ar.edu.unlu.rmimvc.servidor.Servidor;
import main.ar.edu.unlu.poo.batallanaval.model.IPartida;
import main.ar.edu.unlu.poo.batallanaval.model.Partida;

import java.rmi.RemoteException;

public class AppServidor{

    public static void main(String[] args) throws RMIMVCException, RemoteException {
        IPartida partida = new Partida();
        Servidor servidor = new Servidor("127.0.0.1", 8888);
        servidor.iniciar(partida);
        System.out.println("inicio");
    }

}
