package inventario;

// Clase Electronico que hereda de Producto
public class Electronico extends Producto {

    private int garantiaMeses;

    // Constructor
    public Electronico(String nombre, double precio, int cantidad, int garantiaMeses) {
        super(nombre, precio, cantidad);
        this.garantiaMeses = garantiaMeses;
    }

    // Implementacion del metodo abstracto
    @Override
    public double calcularPrecioFinal() {
        return precio + (precio * 0.16); // IVA 16%
    }
}

