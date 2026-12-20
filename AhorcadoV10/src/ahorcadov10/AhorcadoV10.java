/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ahorcadov10;

import java.util.Scanner;

/**
 *
 * @author Usuario
 */
public class AhorcadoV10 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        System.out.println("BIENVENIDO AL JUEGO DEL AHORCADO");
        System.out.println("1. Jugar contra el ordenador");
        System.out.println("2. Competicion entre dos jugadores");

        System.out.print("Selecciona una opcion: ");
        String opcion = teclado.nextLine();

        if (opcion.equals("1")) {

            JuegoAhorcado juego = new JuegoAhorcado();

            juego.seleccionarPalabra();
            juego.mostrarPalabra();
            juego.jugar();

        } else if (opcion.equals("2")) {

            jugarCompeticion();

        } else {

            System.out.println("Opcion no valida.");

        }
    }

    public static void jugarCompeticion() {

        int victorias1 = 0;
        int victorias2 = 0;

        for (int partida = 1; partida <= 5; partida++) {

            System.out.println("PARTIDA " + partida);

            int propone;

            if (partida % 2 == 1) {
                propone = 1;
            } else {
                propone = 2;
            }

            int adivina = 3 - propone;

            JuegoAhorcado juego = new JuegoAhorcado();

            juego.pedirPalabraSecreta(propone);
            juego.mostrarPalabra();

            boolean gano = juego.jugar();

            int ganador;

            if (gano) {
                ganador = adivina;
            } else {
                ganador = propone;
            }

            System.out.println("Gana la partida el jugador " + ganador);

            if (ganador == 1) {
                victorias1++;
            } else {
                victorias2++;
            }

            System.out.println("MARCADOR:");
            System.out.println("Jugador 1: " + victorias1);
            System.out.println("Jugador 2: " + victorias2);

            if (victorias1 == 3 || victorias2 == 3) {
                break;
            }
        }

        System.out.println("FIN DE LA COMPETICION");

        if (victorias1 > victorias2) {
            System.out.println("GANADOR FINAL: JUGADOR 1");
        } else {
            System.out.println("GANADOR FINAL: JUGADOR 2");
        }
    }

}
