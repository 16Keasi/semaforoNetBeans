package semaforo;

import clases.Profesor;

// Clase principal: el profesor pregunta a un alumno por un color (rojo, amarillo o verde)
public class ClaseColor {
    public static void main(String[] args) {
        Profesor teacher = new Profesor();
        String color = teacher.preguntaColor();
        System.out.println("La respuesta recibida es: " + color);
    }
}
