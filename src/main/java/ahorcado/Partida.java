package ahorcado;

public class Partida {

	private final String palabra;
	private final boolean[] descubiertas;

	public Partida(String palabra) {
		this.palabra = palabra.toUpperCase();
		this.descubiertas = new boolean[this.palabra.length()];
	}

	public String getPalabraOculta() {
		StringBuilder sb = new StringBuilder(); //Para ir añadiendo letras y guiones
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
}
