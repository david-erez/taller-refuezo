package Dieciseis;
/* 16. Inventario de Productos
Crea una clase Producto (nombre, precio, cantidad). Crea una clase Inventario que almacene productos y permita agregar, buscar y calcular el valor total del inventario.
Conceptos: composición, colecciones */

public class Producto {
    private String nombre;
    private double precio;
    private int cantidad;

    public Producto(String nombre, double precio, int cantidad) {
        this.nombre = nombre;
        this.precio = precio;
        this.cantidad = cantidad;
    }

    public double calcularTotal() {
        return precio * cantidad;
    }

    public double aplicarDescuento(double porcentaje) {
        double total = calcularTotal();
        double descuento = total * (porcentaje / 100);
        return total - descuento;
    }

    public String getNombre() {
        return nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public int getCantidad() {
        return cantidad;
    }

    public static void main(String[] args) {
        Producto producto = new Producto("Laptop", 800.0, 2);
        System.out.println("Total sin descuento: " + producto.calcularTotal());
        System.out.println("Total con 10% de descuento: " + producto.aplicarDescuento(10));
    } 
}
