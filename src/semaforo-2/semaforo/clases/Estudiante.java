package clases;

public class Estudiante extends Persona {
    // Atributo específico de la clase Estudiante
    private int i_Curso;

    // Constructor
    public Estudiante() {
        // Supone que Persona tiene los atributos protegidos i_Edad y s_Nombre
        this.i_Edad = 25;
        this.s_Nombre = "Luis";
        this.i_Curso = 1;
    }

    // Método para presentarse
    public void presentarse() {
        System.out.println("Soy " + s_Nombre + ", alumno de " + i_Curso +
                " y tengo una edad de: " + i_Edad);
    }

    // Método que usa un objeto de tipo Ordenador
    public String preguntaColor() {
        presentarse();
        Ordenador miPc = new Ordenador();
        return miPc.color();
    }
}
