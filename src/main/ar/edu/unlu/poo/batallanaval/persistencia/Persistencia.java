package main.ar.edu.unlu.poo.batallanaval.persistencia;

import java.io.*;

public final class Persistencia {

    public static boolean existeArchivo(String ruta){
        File archivo = new File(ruta);
        if(archivo.exists() && archivo.length()>0){
            return true;
        }else{
            return false;
        }
    }

    public static void guardar(Object objeto, String ruta) throws IOException {
        try (ObjectOutputStream salida = new ObjectOutputStream(new FileOutputStream(ruta))) {
            salida.writeObject(objeto);
        }
    }

    public static Object recuperar(String ruta) throws IOException, ClassNotFoundException {
        try (ObjectInputStream entrada = new ObjectInputStream(new FileInputStream(ruta))) {
            return entrada.readObject();
        }
    }

    public static void borrar(String ruta){
        new File(ruta).delete();
    }

}
