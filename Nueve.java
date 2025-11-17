/* 
9. Contar palabras en una oración
Solicita al usuario una oración y muestra cuántas palabras contiene y la longitud promedio de las palabras.
Estructuras: cadenas, bucle, condicionales. */

import java.util.Scanner;

public class Nueve {
    public static void mais(String value) {
        String oracion = value;
        String[] palabras = oracion.split(" ");
        System.out.println("Longitud de cada palabra:");
        for (String palabra : palabras) {
        System.out.println("  - \"" + palabra + "\": " + palabra.length() + " letras");
        }
    }

    public static void main(String[] args) {
   Scanner sc = new Scanner(System.in);
        mais(sc.nextLine());
    }
}
