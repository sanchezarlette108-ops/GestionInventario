package inventario;
// Clase Ropa que hereda de Producto
public class Ropa extends Producto {

    private String talla;

    //Constructor
    public Ropa(String nombre, double precio, int cantidad, String talla) {
        super(nombre, precio, cantidad);
        this.talla = talla;
    }

    //Implementacion del metodo abstracto
    @Override
    public double calcularPrecioFinal() {
        return precio + (precio * 0.08); // 8% impuesto
    }
}
