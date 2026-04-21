package co.edu.sistema.modelo;

public class Lote extends Venta {

    public Lote(double valor) {
        super(valor);
    }

    @Override
    public double calcularComision() {
        return valor * 0.06;
    }
}
