package Trece;

import java.util.Scanner;

/* 13. Cuenta Bancaria
Define una clase CuentaBancaria con saldo, titular y número de cuenta. Implementa métodos depositar(), retirar() y mostrarSaldo(). Evita que el saldo sea negativo.
Conceptos: encapsulamiento, validaciones. */
public class Cuenta {
    private String titular;
    private int saldo = 0;

    public Cuenta(String titular, int saldo) {
        this.titular = titular;
        this.saldo = saldo;
    }

    public void depositar(int valor) {
        if (valor < 0) {
            System.out.println("----------error----------");
            System.out.println("usted no puede depositar una cantidad inferior a 0");
        } else {
            saldo += valor;
            System.out.println("se ha deposito: " + valor + " en su cuenta");
        }
    }

    public void retirar(int valur) {
        if (valur < 0) {
            System.out.println("----------error----------");
            System.out.println("usted no puede retirar una cantidad inferior a 0");
        } else if (valur > saldo) {
            System.out.println("----------error----------");
            System.out.println("usted no puede retirar una cantidad superior a su saldo");
        } else {
            saldo -= valur;
            System.out.println("se retiro: " + valur + " en su cuenta");
        }
    }

    public int mostrarSaldo() {
        return saldo;
    }

    public static void main(String[] args) {
        Cuenta cuentaBancaria = new Cuenta("cuenta bancaria", 0);
        Scanner sc = new Scanner(System.in);
        byte valor = 0;

        do {
            System.out.println("que desea haere el ususario? \n 1.depositar \n 2.retirar \n 3.mostrar el saldo \n 4.para salir ");
            valor = sc.nextByte();
            int depositar;
            int retirar;

            switch (valor) {
                case 1:
                    System.out.println("cuanto desea depositar: ");
                    depositar = sc.nextInt();
                    cuentaBancaria.depositar(depositar);
                    break;

                case 2:
                    System.out.println("cuanto desea retirar: ");
                    retirar = sc.nextInt();
                    cuentaBancaria.retirar(retirar);
                    break;

                case 3:
                    System.out.println("su saldo es: ");
                    System.out.println(cuentaBancaria.mostrarSaldo());
                    break;

                case 4:
                    System.out.println("CHAO");
                    break;

                default:
                    break;
            }
        } while (valor != 4);
    }
}
