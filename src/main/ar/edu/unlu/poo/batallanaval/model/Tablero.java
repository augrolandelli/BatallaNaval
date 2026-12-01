package main.ar.edu.unlu.poo.batallanaval.model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Tablero implements Serializable {
    private int filas;
    private int columnas;
    private List<Coordenada> disparosRecibidos;
    private List<Barco> barcos;
    private List<Coordenada> coordenadas;
    private List<Coordenada> ocupadas;


    public Tablero(int filas, int columnas){
        this.filas = filas;
        this.columnas = columnas;

        disparosRecibidos = new ArrayList<>();
        barcos = new ArrayList<>();
        coordenadas = new ArrayList<>();
        ocupadas = new ArrayList<>();

        this.generarCoordenadas();

        barcos.add(new Barco("PORTAAVIONES",5));
        barcos.add(new Barco("ACORAZADO",4));
        barcos.add(new Barco("DESTRUCTOR",3));
        barcos.add(new Barco("SUBMARINO",3));
        barcos.add(new Barco("Patrullero",2));
    }

    private void generarCoordenadas(){
        for(int i = 0; i<filas; i++){
            for(int j = 1; j<=columnas; j++){
                char letra = (char) ('A'+i);
                coordenadas.add(new Coordenada(letra, j));
            }
        }
    }

    public List<Coordenada> getCoordenadas(){
         return List.copyOf(coordenadas);
    }

    public void posicionarBarco(Barco b, Coordenada desde, Orientacion o){
        int lugares = b.getLugares();
        List<Coordenada> ubicacion = new ArrayList<>();
        List<Coordenada> aAgregar = new ArrayList<>();
        if(o.equals(Orientacion.HORIZONTAL)){
            for (int i = desde.getColumna(); i<lugares+desde.getColumna(); i++){

                Coordenada c = new Coordenada(desde.getFila(),i);

                if(!this.coordenadas.contains(c)){
                    throw new PosicionamientoIlegalException("El barco se ubicaria fuera del tablero.");

                }else if(this.getBarcoEn(c)!=null){
                    throw new PosicionamientoIlegalException("Ya hay un barco ubicado en estas posiciones.");
                }else{
                    aAgregar.add(c);
                }
            }
        }else{
            for (int i = 0; i<=lugares-1; i++){
                char fila = (char) (desde.getFila() + i);
                Coordenada c = new Coordenada(fila,desde.getColumna());

                if(!this.coordenadas.contains(c)){
                    throw new PosicionamientoIlegalException("El barco se ubicaria fuera del tablero.");

                }else if(this.getBarcoEn(c)!=null){
                    throw new PosicionamientoIlegalException("Ya hay un barco ubicado en estas posiciones.");
                }else{
                    aAgregar.add(c);
                }
            }
        }
        ubicacion.addAll(aAgregar);
        ocupadas.addAll(ubicacion);
        b.establecerPosicion(ubicacion);
    }

    public Barco getBarcoEn(Coordenada c){
        for(Barco b : barcos){
            if(b.getUbicacion().contains(c)){
                return b;
            }
        }
        return  null;
    }

    public Resultado disparar(Coordenada c){
        if(!this.coordenadas.contains(c)){
            throw new DisparoIlegalException("No puedes disparar fuera del tablero.");
        }
        if(this.fueDisparada(c)){
            return Resultado.REPETIDO;
        }
        Barco b = this.getBarcoEn(c);
        this.disparosRecibidos.add(c);
        if(b==null){
            return Resultado.FALLO;
        }else{
            b.agregarDanio(c);
            if(b.isHundido()){
                return Resultado.HUNDIDO;
            }else{
                return Resultado.ACIERTO;
            }

        }
    }

    public int getFilas(){
        return filas;
    }
    public int getColumnas(){
        return columnas;
    }

    public boolean fueDisparada(Coordenada c){
        if(this.disparosRecibidos.contains(c)){
            return true;
        }else{
            return false;
        }
    }

    public boolean todosHundidos(){
        boolean todos = true;
        for(Barco b : barcos){
            if(!b.isHundido()){
                todos = false;
            }
        }
        return todos;
    }

    public Barco getProximoBarcoSinPosicionar(){
        for(Barco b : barcos){
            if(!b.esPosicionado()){
                return b;
            }
        }
        return null;
    }


}
