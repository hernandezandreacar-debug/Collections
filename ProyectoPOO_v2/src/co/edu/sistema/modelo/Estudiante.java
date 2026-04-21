package co.edu.sistema.modelo;

public class Estudiante extends Persona {

    public Estudiante(String nombre, String id) {
        super(nombre, id);
    }

    @Override
    public void registrar() {
        System.out.println("Estudiante registrado: " + nombre);
    }

    @Override
    public void mostrarInfo() {
        System.out.println("Estudiante: " + nombre);
    }
}
