package co.edu.sistema.modelo;

public class Docente extends Persona {

    public Docente(String nombre, String id) {
        super(nombre, id);
    }

    @Override
    public void registrar() {
        System.out.println("Docente registrado: " + nombre);
    }

    @Override
    public void mostrarInfo() {
        System.out.println("Docente: " + nombre);
    }
}
