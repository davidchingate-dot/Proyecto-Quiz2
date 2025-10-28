Producto.java

UtilEscolar.java

Accesorio.java

TiendaEscolar.java

public class Producto {
    protected String nombre;
    protected double precio;

    public Producto(String nombre, double precio) {
        this.nombre = nombre;
        this.precio = precio;
    }

    public String mostrarInfo() {
        return nombre + " - $" + precio;
    }

    public double getPrecio() {
        return precio;
    }
}
public class UtilEscolar extends Producto {
    private String tipo;

    public UtilEscolar(String nombre, double precio, String tipo) {
        super(nombre, precio);
        this.tipo = tipo;
    }

    @Override
    public String mostrarInfo() {
        return "Útil Escolar: " + nombre + " (" + tipo + ") - $" + precio;
    }
}
public class Accesorio extends Producto {
    private String material;

    public Accesorio(String nombre, double precio, String material) {
        super(nombre, precio);
        this.material = material;
    }

    @Override
    public String mostrarInfo() {
        return "Accesorio: " + nombre + " (Material: " + material + ") - $" + precio;
    }
}
import java.util.ArrayList;

public class TiendaEscolar {
    public static void main(String[] args) {

        // Lista de productos
        ArrayList<Producto> productos = new ArrayList<>();

        productos.add(new UtilEscolar("Cuaderno", 5000, "Rayado"));
        productos.add(new UtilEscolar("Lápiz", 1500, "Grafito HB"));
        productos.add(new UtilEscolar("Colores", 8000, "Caja 12"));
        productos.add(new Accesorio("Borrador", 1000, "Goma"));
        productos.add(new Accesorio("Regla", 2000, "Plástico"));

        // Mostrar lista de productos
        System.out.println("=== TIENDA ESCOLAR ===");
        for (Producto p : productos) {
            System.out.println(p.mostrarInfo());
        }

        // Operación: calcular total de los 3 primeros productos (simula un pedido)
        double total = productos.get(0).getPrecio() + productos.get(1).getPrecio() + productos.get(2).getPrecio();

        System.out.println("\nTotal del pedido: $" + total);
    }
}
