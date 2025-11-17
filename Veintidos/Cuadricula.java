package Veintidos;

import java.util.Scanner;

public class Cuadricula {

    static String [][] cuadrado;

    public static void llenarCuadro(){

        Scanner scanner = new Scanner(System.in);

        System.out.println("ingrese la cantidad de filas de la cuadricula:");
        int filas = scanner.nextInt();

        System.out.println("ingrese la cantidad de columnas de la cuadricula:");
        int columnas = scanner.nextInt();

        cuadrado = new String[filas][columnas];

        // llenar cuadricula
        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                cuadrado[i][j] = "[]";
            }
        }

        // imprimir cuadricula
        System.out.println("\ncuadricula generada:\n");
        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                System.out.print(cuadrado[i][j]);  // ← CORREGIDO
            }
            System.out.println();
        }

        int n = filas - 1;
        int m = columnas - 1;

        long caminos = factorial(n+m) / (factorial(n) * factorial(m));

        System.out.println("\ncaminos posibles solo bajando y a la derecha: " + caminos);
    }

    // factorial aparte
    public static long factorial(int x){
        long f = 1;
        for(int i=1; i<=x; i++){
            f *= i;
        }
        return f;
    }

    public static void main(String[] args) {
        llenarCuadro();
    }
}
