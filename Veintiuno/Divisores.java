package Veintiuno;
/* 21. Números amigos
Dos números son amigos si la suma de los divisores propios del primero es igual al segundo, y viceversa (por ejemplo, 220 y 284). Solicita dos números y determina si son amigos.
Conceptos: bucles, funciones, análisis de divisores. */

import java.util.Scanner;

public class Divisores {

    public static int sumaDivisoresPropios(int n) {
        if (n <= 1) return 0;
        int suma = 1;
        int limite = (int) Math.sqrt(n);
        for (int i = 2; i <= limite; i++) {
            if (n % i == 0) {
                suma += i;
                int otro = n / i;
                if (otro != i) suma += otro;
            }
        }
        return suma;
    }

    public static boolean sonAmigos(int a, int b) {
        return sumaDivisoresPropios(a) == b && sumaDivisoresPropios(b) == a;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese el primer número: ");
        int a = sc.nextInt();
        System.out.print("Ingrese el segundo número: ");
        int b = sc.nextInt();
        sc.close();

        if (a <= 0 || b <= 0) {
            System.out.println("Ingrese números positivos.");
            return;
        }

        if (sonAmigos(a, b)) {
            System.out.printf("%d y %d son números amigos.%n", a, b);
        } else {
            System.out.printf("%d y %d no son números amigos.%n", a, b);
        }
    }
}