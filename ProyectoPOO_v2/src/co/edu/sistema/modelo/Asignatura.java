package co.edu.sistema.modelo;

public class Asignatura {
    private String nombre;
    private Docente docente;

    public Asignatura(String nombre) {
        this.nombre = nombre;
    }

    public void asignarDocente(Docente docente) {
        this.docente = docente;
    }
}
