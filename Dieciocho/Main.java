package Dieciocho;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Circulo circulo = new Circulo();
        Cuadrado cuadrado = new Cuadrado();
        int valor = 0;
        do {
        System.out.println("ingrese: 1.para calcular el area de un triangulo\n2.para calcular el area de un cuadrado\n3.para calcular el area de un circulo\n 4 pa salir");
        Scanner valu =new Scanner(System.in);
        Scanner ingreso =new Scanner(System.in);

        valor=valu.nextInt();
        switch (valor) {
            case 1:
            System.out.println("ingrese la base del triangulo : ");
            double base = ingreso.nextDouble();
            System.out.println("ingrese la altura del triangulo");
            double altura = ingreso.nextDouble();
            Triangulo triangulo = new Triangulo(base, altura);
            triangulo.calcularArea();
            break;
            case 2:
            System.out.println("ingrese la base del cuadrado : ");
            cuadrado.setLado1(ingreso.nextDouble());
            System.out.println("ingrese la altura de el triangulo");
            cuadrado.setLado2(ingreso.nextDouble());
            cuadrado.calcularArea();
            break;
            case 3:
            System.out.println("ingrese el radio para calcular el area de el circulo : ");
            circulo.setRadio(ingreso.nextDouble());
            circulo.calcularArea();
            break;
            case 4:
            System.out.println("chao");
            break;
            default:
                break;
        }
        } while (valor != 4);

    }
}
