/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ahorcadov10;

import java.util.Scanner;

/**
 *
 * @author Usuario
 */
public class JuegoAhorcado {

    String[] palabras = {"CASA", "GATO", "PERRO", "LUNA", "SOL"};
    String palabraSecreta;
    private char[] progreso;
    private int errores = 0;
    private Scanner sc = new Scanner(System.in);

    public void seleccionarPalabra() {
        int posicion = (int) (Math.random() * palabras.length);
        palabraSecreta = palabras[posicion];

        progreso = new char[palabraSecreta.length()];

        for (int i = 0; i < progreso.length; i++) {
            progreso[i] = '_';
        }
    }

    public void mostrarPalabra() {
        System.out.print("Palabra: ");

        for (int i = 0; i < progreso.length; i++) {
            System.out.print(progreso[i] + " ");
        }

        System.out.println();
    }

    public char pedirLetra() {

        System.out.print("Introduce una letra: ");
        String entrada = sc.nextLine().toUpperCase();

        while (entrada.length() != 1 || !Character.isLetter(entrada.charAt(0))) {

            System.out.print("Introduce una sola letra: ");
            entrada = sc.nextLine().toUpperCase();
        }

        return entrada.charAt(0);
    }

    public boolean comprobarLetra(char letra) {

        boolean acierto = false;

        for (int i = 0; i < palabraSecreta.length(); i++) {

            if (palabraSecreta.charAt(i) == letra) {
                progreso[i] = letra;
                acierto = true;
            }
        }

        return acierto;
    }

    public void sumarError() {
        errores++;
        System.out.println("Errores: " + errores + "/6");
    }

    public void dibujarAhorcado() {

        System.out.println(" +---+");
        System.out.println(" |   |");

        switch (errores) {

            case 1:
                System.out.println(" O   |");
                System.out.println("     |");
                System.out.println("     |");
                break;

            case 2:
                System.out.println(" O   |");
                System.out.println(" |   |");
                System.out.println("     |");
                break;

            case 3:
                System.out.println(" O   |");
                System.out.println("/|   |");
                System.out.println("     |");
                break;

            case 4:
                System.out.println(" O   |");
                System.out.println("/|\\  |");
                System.out.println("     |");
                break;

            case 5:
                System.out.println(" O   |");
                System.out.println("/|\\  |");
                System.out.println("/    |");
                break;

            case 6:
                System.out.println(" O   |");
                System.out.println("/|\\  |");
                System.out.println("/ \\  |");
                break;
        }

        System.out.println("     |");
        System.out.println("=======");
    }

    public void jugar() {

        while (errores < 6 && !haGanado()) {

            char letra = pedirLetra();

            boolean acierto = comprobarLetra(letra);

            if (acierto) {
                System.out.println("Letra correcta");
            } else {
                System.out.println("Letra incorrecta");
                sumarError();
                dibujarAhorcado();
            }
            mostrarPalabra();
        }

        if (haGanado()) {
            System.out.println("Has ganado");
        } else {
            System.out.println("Has perdido. Se agotaron los 6 intentos.");
        }

    }

    public boolean haGanado() {

        for (int i = 0; i < progreso.length; i++) {

            if (progreso[i] == '_') {
                return false;
            }
        }

        return true;
    }

}
