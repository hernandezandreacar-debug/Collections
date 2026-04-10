import java.util.HashMap;
import java.util.Map;

public class Banco {
    private Map<String, Double> cuentas;

    public Banco() {
        cuentas = new HashMap<>();
    }

    // Crear cuenta
    public void crearCuenta(String numeroCuenta, double saldoInicial) {
        cuentas.put(numeroCuenta, saldoInicial);
        System.out.println("Cuenta creada: " + numeroCuenta);
    }

    // Consultar saldo
    public void consultarSaldo(String numeroCuenta) {
        if (cuentas.containsKey(numeroCuenta)) {
            System.out.println("Saldo: $" + cuentas.get(numeroCuenta));
        } else {
            System.out.println("Cuenta no encontrada.");
        }
    }

    // Actualizar saldo
    public void actualizarSaldo(String numeroCuenta, double nuevoSaldo) {
        if (cuentas.containsKey(numeroCuenta)) {
            cuentas.put(numeroCuenta, nuevoSaldo);
            System.out.println("Saldo actualizado.");
        } else {
            System.out.println("Cuenta no existe.");
        }
    }
}