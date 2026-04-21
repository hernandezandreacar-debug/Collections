package co.edu.sistema.modelo;

public class Casa extends Venta {

    public Casa(double valor) {
        super(valor);
    }

    @Override
    public double calcularComision() {
        return valor * 0.05;
    }
}
