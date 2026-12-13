# ahorcado-psm

Juego del ahorcado por consola en Java, desarrollado para la práctica individual PSM de la asignatura CMEPPS (Universidad de Huelva). Durante el desarrollo se mide el proceso con Process Dashboard (PSP0.1) y GitHub (issues, milestones y Project).

## Versión 1.0 (jugador contra el sistema)

- El programa elige al azar una palabra de un diccionario interno y la muestra oculta con guiones.
- El jugador introduce letras una a una y se muestran las acertadas en todas sus posiciones.
- Cada fallo suma un intento y se dibuja el ahorcado por fases, con un máximo de 6 fallos.
- La partida termina con victoria al descubrir la palabra o con derrota al llegar a 6 fallos.

## Requisitos

- Java 21 (JDK)
- Maven (opcional, el proyecto también se puede compilar solo con el JDK)

## Compilar y ejecutar

Desde la carpeta raíz del repositorio.

Con el JDK:

```
javac -d out src/main/java/ahorcado/*.java
java -cp out ahorcado.Ahorcado
```

Con Maven:

```
mvn compile
java -cp target/classes ahorcado.Ahorcado
```

También se puede abrir como proyecto Maven en Eclipse o Spring Tool Suite y ejecutar la clase `ahorcado.Ahorcado` (Run As → Java Application).

## Estructura del repositorio

- `src/main/java/ahorcado/`: código fuente (Ahorcado, Partida, Diccionario y Dibujo)
- `docs/`: plan de medición (E1) e informes de cada entrega
- `medicion/`: exportaciones de Process Dashboard y medidas de tamaño de cada versión
