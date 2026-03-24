package inventario;

// Clase Alimento que hereda de Producto
public class Alimento extends Producto {

    private String fechaCaducidad;

    // Constructor
    public Alimento(String nombre, double precio, int cantidad, String fechaCaducidad) {
        super(nombre, precio, cantidad);
        this.fechaCaducidad = fechaCaducidad;
    }

    // Implementacion del metodo abstracto
    @Override
    public double calcularPrecioFinal() {
        return precio + (precio * 0.05); // 5% impuesto
    }
}
