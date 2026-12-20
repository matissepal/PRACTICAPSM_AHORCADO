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
    private String letrasUsadas = "";

    private Scanner sc = new Scanner(System.in);

    public void seleccionarPalabra() {
        int posicion = (int) (Math.random() * palabras.length);
        palabraSecreta = palabras[posicion];

        progreso = new char[palabraSecreta.length()];

        for (int i = 0; i < progreso.length; i++) {
            progreso[i] = '_';
        }
    }

    public void establecerPalabra(String palabra) {

        palabraSecreta = palabra.toUpperCase().trim();
        errores = 0;

        letrasUsadas = "";

        progreso = new char[palabraSecreta.length()];

        for (int i = 0; i < progreso.length; i++) {
            progreso[i] = '_';
        }
    }

    public void pedirPalabraSecreta(int jugador) {

        String palabra = "";

        while (!palabra.matches("[A-Z]+")) {

            System.out.print("Jugador " + jugador
                    + ", introduce una palabra: ");

            palabra = sc.nextLine().toUpperCase().trim();

            if (!palabra.matches("[A-Z]+")) {
                System.out.println("Introduce una palabra valida.");
            }
        }

        establecerPalabra(palabra);

        for (int i = 0; i < 50; i++) {
            System.out.println();
        }

        int jugadorAdivina = 3 - jugador;

        System.out.println("Palabra preparada.");
        System.out.println("Jugador " + jugadorAdivina
                + ", puedes comenzar.");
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
        String entrada = sc.nextLine().toUpperCase().trim();

        while (entrada.length() != 1
                || !Character.isLetter(entrada.charAt(0))
                || letrasUsadas.contains(entrada)) {

            if (letrasUsadas.contains(entrada)) {
                System.out.println("Ya has introducido esa letra.");
            } else {
                System.out.println("Introduce una sola letra valida.");
            }

            System.out.print("Introduce una letra: ");
            entrada = sc.nextLine().toUpperCase().trim();
        }

        letrasUsadas = letrasUsadas + entrada;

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

    public boolean jugar() {

        while (errores < 6 && !haGanado()) {

            char letra = pedirLetra();

            boolean acierto = comprobarLetra(letra);

            if (acierto) {
                System.out.println("¡Letra correcta!");
            } else {
                System.out.println("Letra incorrecta");
                sumarError();
                dibujarAhorcado();
            }

            mostrarPalabra();
        }

        if (haGanado()) {
            System.out.println("¡FELICIDADES! Has ganado.");
            return true;
        } else {
            System.out.println("Has perdido. Se agotaron los 6 intentos.");
            return false;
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
