package Dieciseis;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Inventario {
    private List<Producto> productos;
    
    public Inventario() {
        this.productos = new ArrayList<>();
    }
    public void agregarProducto(Producto producto) {
        productos.add(producto);
        System.out.println("Producto agregado: " + producto.getNombre());
    }
    public Producto buscarProducto(String nombre) {
        for (Producto producto : productos) {
            if (producto.getNombre().equalsIgnoreCase(nombre)) {
                return producto;
            }
        }
        return null;
    }
    public double calcularValorTotal() {
        double total = 0;
        for (Producto producto : productos) {
            total += producto.calcularTotal();
        }
        return total;
    }    
    public void mostrarProductos() {
        if (productos.isEmpty()) {
            System.out.println("El inventario está vacío.");
            return;
        }
        System.out.println("\n--- Inventario de Productos ---");
        for (Producto producto : productos) {
            System.out.println("Nombre: " + producto.getNombre() + 
                             ", Precio: $" + producto.getPrecio() + 
                             ", Cantidad: " + producto.getCantidad() + 
                             ", Total: $" + producto.calcularTotal());
        }
    }
    
    public static void main(String[] args) {
        Inventario inventario = new Inventario();
        
        // Agregar productos
        inventario.agregarProducto(new Producto("laptop", 800.0, 2));
        inventario.agregarProducto(new Producto("mouse", 25.0, 10));
        inventario.agregarProducto(new Producto("teclado", 75.0, 5));
        inventario.agregarProducto(new Producto("monitor", 300.0, 3));
        
        inventario.mostrarProductos();
        
        System.out.println("\n--- Búsqueda ---");
        System.out.println("ingrese el producto que desea buscar:");
        Scanner ne = new Scanner(System.in);
        Producto encontrado = inventario.buscarProducto(ne.nextLine());
        if (encontrado != null) {
            System.out.println("Producto encontrado: " + encontrado.getNombre() + " - $" + encontrado.getPrecio());
        } else {
            System.out.println("Producto no encontrado.");
        }
        
        // Calcular valor total
        System.out.println("\n--- Valor Total del Inventario ---");
        System.out.println("Valor total: $" + inventario.calcularValorTotal());
    }
}
