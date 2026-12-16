package ahorcado;

public class Partida {

	public static final int MAX_FALLOS = 6;

	private final String palabra;
	private final boolean[] descubiertas;
	private int fallos;
	private String letrasProbadas;

	public Partida(String palabra) {
		this.palabra = palabra.toUpperCase();
		this.descubiertas = new boolean[this.palabra.length()];
		this.fallos = 0;
		this.letrasProbadas = "";
	}

	public String getPalabraOculta() {
		StringBuilder sb = new StringBuilder(); // Para ir añadiendo letras y guiones
		for (int i = 0; i < palabra.length(); i++) {
			if (i > 0) {
				sb.append(' ');
			}
			if (descubiertas[i]) {
				sb.append(palabra.charAt(i));
			} else {
				sb.append('_');
			}
		}
		return sb.toString();
	}

	public boolean probarLetra(char letra) {
		char buscada = Character.toUpperCase(letra);
		letrasProbadas = letrasProbadas + buscada;
		boolean acierto = false;
		for (int i = 0; i < palabra.length(); i++) {
			if (palabra.charAt(i) == buscada) {
				descubiertas[i] = true;
				acierto = true;
			}
		}
		if (!acierto) {
			fallos++;
		}
		return acierto;
	}

	public boolean haGanado() {
		for (int i = 0; i < descubiertas.length; i++) {
			if (!descubiertas[i]) {
				return false;
			}
		}
		return true;
	}

	public boolean haPerdido() {
		return fallos >= MAX_FALLOS;
	}

	public boolean haTerminado() {
		return haGanado() || haPerdido();
	}

	public String getPalabra() {
		return palabra;
	}

	public boolean yaProbada(char letra) {
		char buscada = Character.toUpperCase(letra);
		return letrasProbadas.indexOf(buscada) != -1;
	}

	public int getFallos() {
		return fallos;
	}
}
