package ahorcado;

import java.util.Scanner;

public class Ahorcado {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);

		System.out.println("=== EL AHORCADO ===");
		System.out.println("1. Contra el sistema");
		System.out.println("2. Dos jugadores");
		System.out.print("Elige un modo: ");
		String modo = teclado.nextLine().trim();

		while (!modo.equals("1") && !modo.equals("2")) {
			System.out.print("Opcion no valida. Elige 1 o 2: ");
			modo = teclado.nextLine().trim();
		}

		if (modo.equals("1")) {
			Diccionario diccionario = new Diccionario();
			Partida partida = new Partida(diccionario.elegirPalabra());
			jugarPartida(partida, teclado);
		} else {
			jugarDosJugadores(teclado);
		}

		teclado.close();
	}

	private static void jugarDosJugadores(Scanner teclado) {
		System.out.print("Nombre del jugador 1: ");
		String jugador1 = teclado.nextLine().trim();
		System.out.print("Nombre del jugador 2: ");
		String jugador2 = teclado.nextLine().trim();

		String propone = jugador1;
		String adivina = jugador2;
		String respuesta = "s";

		while (respuesta.equalsIgnoreCase("s")) {
			System.out.println();
			System.out.println(propone + " escribe la palabra. " + adivina + " no mires.");
			String palabra = pedirPalabra(teclado);

			// Lineas en blanco para que no se vea la palabra
			for (int i = 0; i < 50; i++) {
				System.out.println();
			}

			System.out.println(adivina + ", te toca adivinar.");
			Partida partida = new Partida(palabra);
			boolean ganaAdivina = jugarPartida(partida, teclado);

			if (ganaAdivina) {
				System.out.println("Gana " + adivina + ".");
			} else {
				System.out.println("Gana " + propone + ".");
			}

			// Cambiar los roles para la siguiente partida
			String aux = propone;
			propone = adivina;
			adivina = aux;

			System.out.print("Otra partida? (s/n): ");
			respuesta = teclado.nextLine().trim();
		}

		System.out.println("Fin del juego.");
	}

	private static boolean jugarPartida(Partida partida, Scanner teclado) {
		mostrarEstado(partida);

		while (!partida.haTerminado()) {
			char letra = pedirLetra(teclado);
			if (partida.probarLetra(letra)) {
				System.out.println("Acierto!");
			} else {
				System.out.println("Fallo. Fallos: " + partida.getFallos() + "/" + Partida.MAX_FALLOS);
			}
			mostrarEstado(partida);
		}

		if (partida.haGanado()) {
			System.out.println("Has ganado! La palabra era " + partida.getPalabra() + ".");
		} else {
			System.out.println("Has perdido. La palabra era " + partida.getPalabra() + ".");
		}
		return partida.haGanado();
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

	private static String pedirPalabra(Scanner teclado) {
		System.out.print("Palabra secreta: ");
		String palabra = teclado.nextLine().trim().toUpperCase();

		while (!esValida(palabra)) {
			System.out.print("Palabra no valida, solo letras. Escribela otra vez: ");
			palabra = teclado.nextLine().trim().toUpperCase();
		}
		return palabra;
	}

	private static boolean esValida(String palabra) {
		if (palabra.isEmpty()) {
			return false;
		}
		for (int i = 0; i < palabra.length(); i++) {
			if (!Character.isLetter(palabra.charAt(i))) {
				return false;
			}
		}
		return true;
	}

}
