package co.edu.sistema.modelo;

import co.edu.sistema.interfaces.Comisionable;

public abstract class Venta implements Comisionable {
    protected double valor;

    public Venta(double valor) {
        this.valor = valor;
    }
}
