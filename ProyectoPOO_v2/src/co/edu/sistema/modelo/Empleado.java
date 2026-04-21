package co.edu.sistema.modelo;

import java.util.ArrayList;

public class Empleado {

    private String nombre;
    private ArrayList<Venta> ventas = new ArrayList<>();

    public Empleado(String nombre) {
        this.nombre = nombre;
    }

    public void agregarVenta(Venta v) {
        ventas.add(v);
    }

    public double calcularTotalComision() {
        double total = 0;
        for (Venta v : ventas) {
            total += v.calcularComision();
        }
        return total;
    }
}
