package inventario;

public class Main {
    public static void main(String[] args) {

        // Creamos objetos de diferentes tipos usando la misma referencia (Produto)
        Producto p1 = new Electronico("Laptop", 11000, 5, 12);
        Producto p2 = new Alimento("Mango", 30, 50, "2026-12-01");
        Producto p3 = new Ropa("Blusa", 500, 15, "M");

        // Arreglo de productos
        Producto[] productos = {p1, p2, p3};

        // Recorremos y mostramos informacion
        for (Producto p : productos) {
            p.mostrarInfo();
            System.out.println("Precio final: " + p.calcularPrecioFinal());
            System.out.println("---------------------");
        }

    }
}

