package clases;

public class Profesor extends Persona {

    // Constructor por defecto
    public Profesor() {
        super("Profesor García", 40); // puedes cambiar nombre/edad
    }

    // Método que pregunta al estudiante por el color
    public String preguntaColor() {
        Estudiante alumno = new Estudiante();
        String colorRecibido = alumno.preguntaColor();
        System.out.println("El estudiante respondió que su ordenador es de color: " + colorRecibido);
        return colorRecibido;
    }
}