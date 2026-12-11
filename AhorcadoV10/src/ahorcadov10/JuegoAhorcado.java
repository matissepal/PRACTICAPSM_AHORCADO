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

}
