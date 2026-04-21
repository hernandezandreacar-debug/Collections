package co.edu.sistema.main;

import co.edu.sistema.modelo.*;

public class Principal {
    public static void main(String[] args) {

        Estudiante est = new Estudiante("Andrea", "1");
        Docente doc = new Docente("Carlos", "2");

        est.registrar();
        doc.registrar();

        Asignatura mat = new Asignatura("Matemáticas");
        mat.asignarDocente(doc);

        Nota nota = new Nota(4.5);
        System.out.println("Nota: " + nota.getValor());
    }
}
