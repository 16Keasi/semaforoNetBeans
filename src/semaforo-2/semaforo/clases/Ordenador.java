package clases;

import java.util.Random;

public class Ordenador {
    private static final String[] COLORES = {"rojo", "amarillo", "verde"};
    private final Random random;

    public Ordenador() {
        this.random = new Random();
    }

    public String color() {
        int index = random.nextInt(COLORES.length);
        return COLORES[index];
    }
}
