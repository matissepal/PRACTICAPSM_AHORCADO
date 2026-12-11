/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ahorcadov10;

/**
 *
 * @author Usuario
 */
public class AhorcadoV10 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {

        JuegoAhorcado juego = new JuegoAhorcado();

        System.out.println("BIENVENIDO AL JUEGO DEL AHORCADO");

        juego.seleccionarPalabra();
        juego.mostrarPalabra();

        char letra = juego.pedirLetra();

        boolean acierto = juego.comprobarLetra(letra);

        if (acierto) {
            System.out.println("¡Letra correcta!");
        } else {
            System.out.println("Letra incorrecta");
        }

        juego.mostrarPalabra();
    }

}
