package ahorcado;

import java.util.Random;

public class Diccionario {

    private static final String[] PALABRAS = {
        "CALIDAD", "PROGRAMA", "TECLADO", "PANTALLA", "ORDENADOR",
        "INFORMATICA", "RATON", "INTERFAZ", "UNIVERSIDAD", "MANTENIMIENTO"
    };

    private final Random random = new Random();

    //Devuelve una palabra a azar de la lista
    public String elegirPalabra() {
        return PALABRAS[random.nextInt(PALABRAS.length)];
    }
}
