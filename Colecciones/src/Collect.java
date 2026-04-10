import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Collect {

    public void listarProductos(){

        List<String> Productlist = new ArrayList<>();
        Productlist.add("Shampoo");          // agrega elemento
        Productlist.add("Arroz");
        Productlist.add("Agua");
        System.out.println("- tamaño inicial de la lista: " + Productlist.size() + " elementos");
        System.out.println("- Elementos iniciales de la lista: " + Productlist);

        System.out.println("- Eliminación de producto: " + Productlist.remove("Agua"));            // elimina por valor
        Productlist.set(1, "Jabón");         // reemplaza en índice

        System.out.println("- tamaño final de la lista: " + Productlist.size() + " elementos");          // Calcular el tamaño
        System.out.println("- Elementos finales de la lista: " + Productlist);                 // [Uno, NuevoTres]
    }

    public void listaNumeros(){
        Set<Integer> numberList = new HashSet<>();
        numberList.add(5);
        numberList.add(10);
        numberList.add(15);
        System.out.println("- Tamaño de la lista de números: " + numberList.size());

        System.out.println(numberList.contains(10)); // true
        System.out.println("- Eliminación de elemento: " + numberList.remove(5));                        // elimina
        System.out.println("- Lista vacia: " + numberList.isEmpty());    // false
        System.out.println("- tamaño final de la lista de números: " + numberList);              // [10, 15]
    }

}