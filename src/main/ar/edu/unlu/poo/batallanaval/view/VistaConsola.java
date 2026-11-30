package main.ar.edu.unlu.poo.batallanaval.view;

import main.ar.edu.unlu.poo.batallanaval.controller.Controller;
import main.ar.edu.unlu.poo.batallanaval.model.*;

import java.rmi.RemoteException;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

public class VistaConsola implements IVista{

    private Controller controller;
    private Scanner sc;

    public VistaConsola(){
        this.sc = new Scanner(System.in);
    }
/*
    @Override
    public void setControlador(Controller c) {
        this.controller = c;
    }

    @Override
    public void mostrarTablero(Jugador j) {

    }

    @Override
    public void mostrarIngresoJugador() {
        System.out.print("Nombre jugador: ");
        String nombre = this.sc.nextLine();
        this.controller.conectarJugador(nombre);
    }

    @Override
    public void mostrarDisparo(Resultado r) {
        switch (r){
            case Resultado.ACIERTO:
                System.out.println("ACIERTO");
                break;
            case Resultado.HUNDIDO:
                System.out.println("ACIERTESTASTE Y HUNDISTE UN BARCO");
                break;
            case Resultado.FALLO:
                System.out.println("FALLO");
                break;
            case Resultado.REPETIDO:
                System.out.println("YA HABIAS DISPARADO AQUI");
                break;
        }
    }

    @Override
    public void mostrarJugadorGanador(Jugador j) {
        System.out.println("GANO "+j.getNombre());
    }

    public void iniciar(){
        this.mostrarIngresoJugador();
        posicionarFlota(1);
        posicionarFlota(2);
        System.out.println("ARRANCA "+ this.controller.jugadorActual());
        bucleDisparos();
    }

    @Override
    public void mostrarJugadorConectado() {
        System.out.println("SE CONECTO UN JUGADOR");
    }

    @Override
    public void mostrarJugadorListo() {
        System.out.println("JUGADOR LISTO");
    }

    @Override
    public void mostrarComienzoPartida() {
        System.out.println("ARRANCA X JUGADOR");
    }

    public void bucleDisparos(){
        while(!this.controller.hayGanador()){
            String jugadorActual = this.controller.jugadorActual();
            System.out.println("=== TURNO "+ jugadorActual.toUpperCase(Locale.ROOT) + " ===" );
            System.out.println("EFECTUAR DISPARO ");
            System.out.print("Fila: ");
            char fila = ingresarCharacter();
            System.out.print("Columna: ");
            int columna = this.ingresarEntero();
            try{
                this.controller.disparar(fila,columna);
            }catch (DisparoIlegalException e){
                System.out.print(e.getMessage() + " Intente nuevamente: ");
            }

        }
    }

    public void posicionarFlota(int jugador){
        while(this.controller.faltanPosicionarBarcos(jugador)){
            System.out.println("JUGADOR "+jugador);
            System.out.println(this.controller.proximoBarco(jugador));
            System.out.print("Fila: ");
            char fila = ingresarCharacter();
            System.out.print("Columna: ");
            int columna = this.ingresarEntero();
            System.out.print("Orientacion (HORIZONTAL-VERTICAL): ");
            String orientacion = this.sc.nextLine();

            try{
                this.controller.posicionarBarco(jugador,fila,columna, orientacion);
            }catch (PosicionamientoIlegalException e){
                System.out.println(e.getMessage());
            }

        }
    }

    public int ingresarEntero(){
        int numero = 0;
        boolean valido = false;

        while (!valido) {
            try {
                numero = sc.nextInt();
                sc.nextLine();
                valido = true;
            } catch (InputMismatchException e) {
                System.out.print("Error: debes ingresar un número entero válido, intenta nuevamente: ");
                sc.nextLine();
            }
        }

        return numero;
    }

    public char ingresarCharacter(){
        String caracter = "";
        boolean valido = false;

        while (!valido) {
            caracter = sc.nextLine();

            caracter = caracter.trim().toUpperCase(Locale.ROOT);

            if(caracter.length()==1 && Character.isLetter(caracter.charAt(0))){
                valido = true;
            }else{
                System.out.print("Error: debes ingresar un caracter válido, intenta nuevamente: ");
            }
        }
        char c = caracter.charAt(0);
        return c;
    }
    */

    @Override
    public void mostrarSala(List<String> conectados) {
        for(String n : conectados){
            System.out.println(n);
        }
    }

    @Override
    public void mostrarError(String error) {
        System.out.println(error);
    }

    @Override
    public void mostrarTablero() {

    }

    @Override
    public void mostrarTableroPropio(EstadoCasilla[][] tableroPropio, String proxBarco) {

    }

    @Override
    public void mostrarTableroRival(EstadoCasilla[][] tableroRival, String proxBarco) {

    }

    @Override
    public void mostrarGanador(String nombre, List<String> top5) {

    }

    @Override
    public void comienzoPartida() {

    }

    @Override
    public void turno(boolean turno) {

    }

}
