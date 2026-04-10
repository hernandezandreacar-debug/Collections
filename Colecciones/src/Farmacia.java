import java.util.HashSet;
import java.util.Set;

public class Farmacia {
    private Set<String> medicamentos;

    public Farmacia() {
        medicamentos = new HashSet<>();
    }

    // Agregar medicamento
    public void agregarMedicamento(String medicamento) {
        if (medicamentos.add(medicamento)) {
            System.out.println("Medicamento agregado: " + medicamento);
        } else {
            System.out.println("El medicamento ya existe.");
        }
    }

    // Mostrar medicamentos
    public void mostrarMedicamentos() {
        System.out.println("Medicamentos disponibles:");
        for (String m : medicamentos) {
            System.out.println("- " + m);
        }
    }

    // Verificar stock
    public void verificarMedicamento(String medicamento) {
        if (medicamentos.contains(medicamento)) {
            System.out.println("El medicamento está disponible.");
        } else {
            System.out.println("El medicamento NO está disponible.");
        }
    }

    // Eliminar medicamento
    public void eliminarMedicamento(String medicamento) {
        if (medicamentos.remove(medicamento)) {
            System.out.println("Medicamento eliminado: " + medicamento);
        } else {
            System.out.println("No se encontró el medicamento.");
        }
    }
}