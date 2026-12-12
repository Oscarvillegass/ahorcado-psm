package ahorcado;

public class Ahorcado {

    public static void main(String[] args) {
        Diccionario diccionario = new Diccionario();
        Partida partida = new Partida(diccionario.elegirPalabra());

        System.out.println("=== EL AHORCADO ===");
        System.out.println("Palabra: " + partida.getPalabraOculta());
    }
}
