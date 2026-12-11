/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ahorcadov10;

/**
 *
 * @author Usuario
 */
public class JuegoAhorcado {

    String[] palabras = {"CASA", "GATO", "PERRO", "LUNA", "SOL"};
    String palabraSecreta;
    private char[] progreso;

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

}
