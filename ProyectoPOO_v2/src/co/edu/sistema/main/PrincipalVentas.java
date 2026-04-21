package co.edu.sistema.main;

import co.edu.sistema.modelo.*;

public class PrincipalVentas {
    public static void main(String[] args) {

        Empleado emp = new Empleado("Andrea");

        emp.agregarVenta(new Casa(100000000));
        emp.agregarVenta(new Apartamento(80000000));
        emp.agregarVenta(new Lote(50000000));

        System.out.println("Total comisión: " + emp.calcularTotalComision());
    }
}
