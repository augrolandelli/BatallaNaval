package main.ar.edu.unlu.poo.batallanaval.servidor;

import ar.edu.unlu.rmimvc.RMIMVCException;
import ar.edu.unlu.rmimvc.Util;
import ar.edu.unlu.rmimvc.servidor.Servidor;
import main.ar.edu.unlu.poo.batallanaval.model.IPartida;
import main.ar.edu.unlu.poo.batallanaval.model.Partida;
import main.ar.edu.unlu.poo.batallanaval.persistencia.Persistencia;

import javax.swing.*;
import java.rmi.RemoteException;
import java.util.List;

public class AppServidor{

    public static void main(String[] args) throws RMIMVCException, RemoteException {
        List<String> ips = Util.getIpDisponibles();

        String ip = (String) JOptionPane.showInputDialog(null, "Elegí la IP del servidor",
                "Batalla Naval - Servidor", JOptionPane.QUESTION_MESSAGE, null,
                ips.toArray(), ips.get(0));

        boolean reanudar = false;
        if (Persistencia.existeArchivo("partida.dat")) {
            int r = JOptionPane.showConfirmDialog(null, "Hay una partida guardada. queres reanudarla?",
                    "Batalla Naval - Servidor", JOptionPane.YES_NO_OPTION);
            reanudar = (r == JOptionPane.YES_OPTION);
        }
        IPartida partida = new Partida(reanudar);
        Servidor servidor = new Servidor(ip, 8888);
        servidor.iniciar(partida);
        System.out.println("inicio");
    }

}
