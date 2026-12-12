package ahorcado;

import java.util.Scanner;

public class Ahorcado {

    public static void main(String[] args) {
        Diccionario diccionario = new Diccionario();
        Partida partida = new Partida(diccionario.elegirPalabra());

        System.out.println("=== EL AHORCADO ===");
        mostrarEstado(partida);

        Scanner teclado = new Scanner(System.in);

        while (!partida.palabraCompleta() && partida.getFallos() < Partida.MAX_FALLOS) {
            char letra = pedirLetra(teclado);
            if (partida.probarLetra(letra)) {
                System.out.println("Acierto!");
            } else {
                System.out.println("Fallo. Fallos: " + partida.getFallos() + "/" + Partida.MAX_FALLOS);
            }
            mostrarEstado(partida);
        }

        System.out.println("Fin de la partida.");
        teclado.close();
    }

    private static void mostrarEstado(Partida partida) {
        System.out.println(Dibujo.obtener(partida.getFallos()));
        System.out.println("Palabra: " + partida.getPalabraOculta());
    }

    private static char pedirLetra(Scanner teclado) {
        while (true) {
            System.out.print("Introduce una letra: ");
            String entrada = teclado.nextLine().trim();
            if (entrada.length() == 1 && Character.isLetter(entrada.charAt(0))) {
                return Character.toUpperCase(entrada.charAt(0));
            }
            System.out.println("Escribe una sola letra.");
        }
    }
}
