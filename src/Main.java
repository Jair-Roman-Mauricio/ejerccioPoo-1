import java.util.ArrayList;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        List<Producto> productos = new ArrayList<>();

        productos.add(new Producto("Laptop",3500));
        productos.add(new Producto("Tablet",3000));
        productos.add(new Producto("Mouse",-300));

        double total =0;

        for  (Producto producto : productos) {
            if(producto.getPrecio()>0) {
                total += producto.getPrecio();
                producto.mostrar();
            }
        }

        System.out.println("Total: "+total);


    }
}