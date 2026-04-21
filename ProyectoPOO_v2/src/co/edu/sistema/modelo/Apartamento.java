package co.edu.sistema.modelo;

public class Apartamento extends Venta {

    public Apartamento(double valor) {
        super(valor);
    }

    @Override
    public double calcularComision() {
        return valor * 0.04;
    }
}
