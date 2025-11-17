package Veinticuatro;

import java.util.Scanner;
import java.util.HashSet;
import java.util.Set;

/* 24. Ahorcado básico (juego de texto)
Crea un programa que seleccione una palabra secreta al azar y permita al usuario adivinarla letra por letra. Finaliza cuando adivine toda la palabra o se quede sin intentos.
Conceptos: cadenas, bucles, condicionales, control de estados. */

public class Ahorcate {
    private static final String[] PALABRAS = {"camara", "soplar", "mechero", "mesa", "bomba", "musica", "caparazon", "silla", "tapa", "crema", "talco", "bebe", "amazonas", "litio"};
    private static final int INTENTOS_MAX = 6;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        String palabra = PALABRAS[(int) (Math.random() * PALABRAS.length)];
        int longitud = palabra.length();
        char[] adivinada = new char[longitud];
        Set<Character> letrasAdivinadas = new HashSet<>();
        Set<Character> letrasIncorrectas = new HashSet<>();
        int intentosRestantes = INTENTOS_MAX;
        
        for (int i = 0; i < longitud; i++) {
            adivinada[i] = '-';
        }
        
        System.out.println("¡Bienvenido al Ahorcado!");
        System.out.println("Tienes " + INTENTOS_MAX + " intentos para adivinar la palabra.\n");
        
        while (intentosRestantes > 0) {
            mostrarEstado(adivinada, letrasIncorrectas, intentosRestantes);
            
            if (palabraCompleta(adivinada)) {
                System.out.println("\nadivinaste la palabra: " + palabra);
                break;
            }
            
            System.out.print("\ningresa una letra: ");
            String entrada = sc.nextLine().toLowerCase();
            
            if (entrada.length() != 1 || !Character.isLetter(entrada.charAt(0))) {
                System.out.println("Por favor, ingresa solo una letra.");
                continue;
            }
            
            char letra = entrada.charAt(0);
            
            if (letrasAdivinadas.contains(letra) || letrasIncorrectas.contains(letra)) {
                System.out.println("ya habias ingresado esa letra.");
                continue;
            }
            
            if (palabra.contains(String.valueOf(letra))) {
                letrasAdivinadas.add(letra);
                for (int i = 0; i < palabra.length(); i++) {
                    if (palabra.charAt(i) == letra) {
                        adivinada[i] = letra;
                    }
                }
                System.out.println("correcto la letra está en la palabra.");
            } else {
                letrasIncorrectas.add(letra);
                intentosRestantes--;
                System.out.println(" Letra incorrecta. Te quedan " + intentosRestantes + " intentos.");
            }
        }
        
        if (intentosRestantes == 0) {
            System.out.println("\n¡Game Over! La palabra era: " + palabra);
        }
        
        sc.close();
    }
    
    public static void mostrarEstado(char[] adivinada, Set<Character> letrasIncorrectas, int intentos) {
        System.out.print("\nPalabra: ");
        for (char c : adivinada) {
            System.out.print(c + " ");
        }
        System.out.println("\nLetras incorrectas: " + (letrasIncorrectas.isEmpty() ? "ninguna" : letrasIncorrectas));
        System.out.println("Intentos restantes: " + intentos);
    }
    
    public static boolean palabraCompleta(char[] adivinada) {
        for (char c : adivinada) {
            if (c == '-') return false;
        }
        return true;
    }
}