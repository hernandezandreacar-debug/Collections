package co.edu.sistema.modelo;

import co.edu.sistema.interfaces.OperacionesAcademicas;

public abstract class Persona implements OperacionesAcademicas {
    protected String nombre;
    protected String id;

    public Persona(String nombre, String id) {
        this.nombre = nombre;
        this.id = id;
    }

    public abstract void mostrarInfo();
}
