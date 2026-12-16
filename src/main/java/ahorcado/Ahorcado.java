package ahorcado;

import java.util.Scanner;

public class Ahorcado {

	private static final int PARTIDAS = 5;
	private static final int VICTORIAS_PARA_GANAR = 3;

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
		String[] nombres = new String[2];
		int[] puntos = new int[2];

		System.out.print("Nombre del jugador 1: ");
		nombres[0] = teclado.nextLine().trim();
		System.out.print("Nombre del jugador 2: ");
		nombres[1] = teclado.nextLine().trim();

		int propone = 0; // Posicion del jugador que propone la palabra (0 o 1)
		int numPartida = 1;

		while (puntos[0] < VICTORIAS_PARA_GANAR && puntos[1] < VICTORIAS_PARA_GANAR) {
			int adivina = 1 - propone;

			System.out.println();
			System.out.println("Partida " + numPartida + " de " + PARTIDAS);
			System.out.println(nombres[propone] + " escribe la palabra. " + nombres[adivina] + " no mires.");
			String palabra = pedirPalabra(teclado);

			// Lineas en blanco para que no se vea la palabra
			for (int i = 0; i < 50; i++) {
				System.out.println();
			}

			System.out.println(nombres[adivina] + ", te toca adivinar.");
			Partida partida = new Partida(palabra);
			boolean ganaAdivina = jugarPartida(partida, teclado);

			if (ganaAdivina) {
				puntos[adivina]++;
				System.out.println("Gana " + nombres[adivina] + ".");
			} else {
				puntos[propone]++;
				System.out.println("Gana " + nombres[propone] + ".");
			}

			System.out.println("Marcador: " + nombres[0] + " " + puntos[0] + " - " + puntos[1] + " " + nombres[1]);

			// Cambiar los roles para la siguiente partida
			propone = adivina;
			numPartida++;
		}

		int ganador;
		if (puntos[0] > puntos[1]) {
			ganador = 0;
		} else {
			ganador = 1;
		}
		System.out.println();
		System.out.println(nombres[ganador] + " gana el enfrentamiento " + puntos[0] + " - " + puntos[1] + ".");
	}

	private static boolean jugarPartida(Partida partida, Scanner teclado) {
		mostrarEstado(partida);

		while (!partida.haTerminado()) {
			char letra = pedirLetra(teclado);
			if (partida.yaProbada(letra)) {
				System.out.println("Ya has probado esa letra.");
			} else if (partida.probarLetra(letra)) {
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
