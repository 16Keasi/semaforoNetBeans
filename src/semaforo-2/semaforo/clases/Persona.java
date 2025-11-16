package clases;

// Clase base utilizada para herencia de Estudiante y Profesor
public class Persona {
    // Atributos (mejor declararlos como 'protected' para que las subclases puedan acceder)
    protected int i_Edad;
    protected String s_Nombre;

    // Constructor vacío
    public Persona() {}

    // Constructor con parámetros
    public Persona(String nombre, int edad) {
        this.s_Nombre = nombre;
        this.i_Edad = edad;
    }

    // Métodos getter y setter
    public int getEdad() {
        return i_Edad;
    }

    public void setEdad(int edad) {
        this.i_Edad = edad;
    }

    public String getNombre() {
        return s_Nombre;
    }

    public void setNombre(String nombre) {
        this.s_Nombre = nombre;
    }

    // Método común para mostrar información
    public void presentarse() {
        System.out.println("Soy " + s_Nombre + " y tengo " + i_Edad + " años.");
    }
}

