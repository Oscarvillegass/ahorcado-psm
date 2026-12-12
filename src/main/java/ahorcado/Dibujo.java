package ahorcado;

public class Dibujo {

    private static final String[] FASES = {
        // 0 fallos: solo la horca
        "  +---+\n"
        + "  |   |\n"
        + "      |\n"
        + "      |\n"
        + "      |\n"
        + "=========",
        // 1 fallo: cabeza
        "  +---+\n"
        + "  |   |\n"
        + "  O   |\n"
        + "      |\n"
        + "      |\n"
        + "=========",
        // 2 fallos: cuerpo
        "  +---+\n"
        + "  |   |\n"
        + "  O   |\n"
        + "  |   |\n"
        + "      |\n"
        + "=========",
        // 3 fallos: brazo izquierdo
        "  +---+\n"
        + "  |   |\n"
        + "  O   |\n"
        + " /|   |\n"
        + "      |\n"
        + "=========",
        // 4 fallos: brazo derecho
        "  +---+\n"
        + "  |   |\n"
        + "  O   |\n"
        + " /|\\  |\n"
        + "      |\n"
        + "=========",
        // 5 fallos: pierna izquierda
        "  +---+\n"
        + "  |   |\n"
        + "  O   |\n"
        + " /|\\  |\n"
        + " /    |\n"
        + "=========",
        // 6 fallos: pierna derecha (dibujo completo)
        "  +---+\n"
        + "  |   |\n"
        + "  O   |\n"
        + " /|\\  |\n"
        + " / \\  |\n"
        + "========="
    };

    public static String obtener(int fallos) {
        int indice = Math.max(0, Math.min(fallos, FASES.length - 1));
        return FASES[indice];
    }
}
