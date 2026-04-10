public class Principal {
    public static void main(String[] args) {

        // LIST
        CarritoCompras carrito = new CarritoCompras();
        carrito.agregarProducto("Zapatos");
        carrito.agregarProducto("Sandalias");
        carrito.mostrarCarrito();
        carrito.eliminarProducto("Zapatos");

        // SET
        Farmacia farmacia = new Farmacia();
        farmacia.agregarMedicamento("Paracetamol");
        farmacia.agregarMedicamento("Ibuprofeno");
        farmacia.agregarMedicamento("Paracetamol"); // duplicado
        farmacia.mostrarMedicamentos();
        farmacia.verificarMedicamento("Ibuprofeno");
        farmacia.eliminarMedicamento("Ibuprofeno");

        // MAP
        Banco banco = new Banco();
        banco.crearCuenta("12345", 1000);
        banco.consultarSaldo("12345");
        banco.actualizarSaldo("12345", 2000);
        banco.consultarSaldo("12345");
    }
}