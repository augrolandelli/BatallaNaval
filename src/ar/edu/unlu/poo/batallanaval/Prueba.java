package ar.edu.unlu.poo.batallanaval;

import ar.edu.unlu.poo.batallanaval.model.*;
import com.sun.source.tree.WhileLoopTree;

public class Prueba {
    public static void main(String[] args){
        Jugador j1 = new Jugador("Augusto");
        Jugador j2 = new Jugador("Rafaela");

        Tablero t1 = new Tablero(10,10);
        Tablero t2 = new Tablero(10,10);


        j1.addTablero(t1);
        j2.addTablero(t2);

        Partida partida = new Partida();

        t1.generarCoordenadas();
        t2.generarCoordenadas();

        Barco patrullero1 = new Barco("Patrullero", 2);

        Barco patrullero2 = new Barco("Patrullero", 2);

        t1.posicionarBarco(patrullero1, new Coordenada('H', 4), Orientacion.VERTICAL);

        t2.posicionarBarco(patrullero2, new Coordenada('I', 5), Orientacion.HORIZONTAL);

        Coordenada disparo1_1 = new Coordenada('I',6);
        Resultado r1_1 = t2.disparar(disparo1_1);
        if(r1_1==Resultado.ACIERTO){
            System.out.println("ACIERTO");
        }else if(r1_1 == Resultado.FALLO){
            System.out.println("FALLO");
        }else if(r1_1 == Resultado.HUNDIDO){
            System.out.println("HUNDISTE UN BARCO");
        }else{
            System.out.println("YA DISPARASTE AQUI");
        }
        imprimirPantalla(t1, t2);

        Coordenada disparo2_1 = new Coordenada('H',4);
        Resultado r2_1 = t1.disparar(disparo2_1);
        if(r2_1==Resultado.ACIERTO){
            System.out.println("ACIERTO");
        }else if(r2_1 == Resultado.FALLO){
            System.out.println("FALLO");
        }else if(r2_1 == Resultado.HUNDIDO){
            System.out.println("HUNDISTE UN BARCO");
        }else{
            System.out.println("YA DISPARASTE AQUI");
        }
        imprimirPantalla(t2, t1);

        Coordenada disparo1_2 = new Coordenada('I',4);
        Resultado r1_2 = t2.disparar(disparo1_2);
        if(r1_2==Resultado.ACIERTO){
            System.out.println("ACIERTO");
        }else if(r1_2 == Resultado.FALLO){
            System.out.println("FALLO");
        }else if(r1_2 == Resultado.HUNDIDO){
            System.out.println("HUNDISTE UN BARCO");
        }else{
            System.out.println("YA DISPARASTE AQUI");
        }
        imprimirPantalla(t1, t2);

        Coordenada disparo2_2 = new Coordenada('H',4);
        Resultado r2_2 = t1.disparar(disparo2_2);
        if(r2_2==Resultado.ACIERTO){
            System.out.println("ACIERTO");
        }else if(r2_2 == Resultado.FALLO){
            System.out.println("FALLO");
        }else if(r2_2 == Resultado.HUNDIDO){
            System.out.println("HUNDISTE UN BARCO");
        }else{
            System.out.println("YA DISPARASTE AQUI");
        }

        Coordenada disparo2_3 = new Coordenada('I',4);
        Resultado r2_3 = t1.disparar(disparo2_3);
        if(r2_3==Resultado.ACIERTO){
            System.out.println("ACIERTO");
        }else if(r2_3 == Resultado.FALLO){
            System.out.println("FALLO");
        }else if(r2_3 == Resultado.HUNDIDO){
            System.out.println("HUNDISTE UN BARCO");
        }else{
            System.out.println("YA DISPARASTE AQUI");
        }
        imprimirPantalla(t2, t1);







    }

    private static void imprimirPantalla(Tablero mio, Tablero rival) {
        System.out.println("TUS DISPAROS");
        imprimirTablero(rival, false);
        System.out.println("=".repeat(3 * rival.getColumnas() + 3));
        System.out.println("TUS BARCOS");
        imprimirTablero(mio, true);
        System.out.println();
    }

    private static void imprimirTablero(Tablero t, boolean mostrarBarcos) {
        // Encabezado con los números de columna
        System.out.print("   ");
        for (int col = 1; col <= t.getColumnas(); col++) {
            System.out.printf("%3d", col);
        }
        System.out.println();

        for (int f = 0; f < t.getFilas(); f++) {
            char fila = (char) ('A' + f);
            System.out.printf("%-3s", fila);

            for (int col = 1; col <= t.getColumnas(); col++) {
                Coordenada c = new Coordenada(fila, col);
                boolean hayBarco = t.getBarcoEn(c) != null;

                String simbolo;
                if (t.fueDisparada(c)) {
                    simbolo = hayBarco ? "X" : "O";   // disparo: acierto o agua
                } else if (hayBarco && mostrarBarcos) {
                    simbolo = "B";                    // barco sin tocar (solo en el mío)
                } else {
                    simbolo = "~";                    // agua o barco oculto
                }
                System.out.printf("%3s", simbolo);
            }
            System.out.println();
        }
    }
}
