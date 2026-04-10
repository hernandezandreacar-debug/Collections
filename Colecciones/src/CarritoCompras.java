import java.util.ArrayList;
import java.util.List;

public class CarritoCompras {
    private List<String> productos;

    public CarritoCompras() {
        productos = new ArrayList<>();
    }

    // Agregar producto
    public void agregarProducto(String producto) {
        productos.add(producto);
        System.out.println("Producto agregado: " + producto);
    }

    // Eliminar producto
    public void eliminarProducto(String producto) {
        if (productos.remove(producto)) {
            System.out.println("Producto eliminado: " + producto);
        } else {
            System.out.println("El producto no está en el carrito.");
        }
    }

    // Mostrar carrito
    public void mostrarCarrito() {
        System.out.println("Contenido del carrito:");
        for (String p : productos) {
            System.out.println("- " + p);
        }
    }
}