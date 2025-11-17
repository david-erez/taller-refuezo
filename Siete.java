/* 7. Cajero automático simplificado
Simula un cajero: el usuario tiene un saldo inicial. Puede elegir entre depositar, retirar o consultar saldo hasta que elija salir.
Estructuras: menú con b *///ucle do-while o while, condicionales.

import java.util.Scanner;

public class Siete {
private static int saldo = 0;
public int getSaldo() {
    return saldo;
}
public void setSaldo(int saldo) {
    this.saldo = saldo;
}
public static void depositar(int valor){
    if (valor < 0) {
        System.out.println("----------error----------");
        System.out.println("usted no puede depositar una cantidad inferior a 0");
    }
    else{
        saldo += valor;
        System.out.println("se ha deposito: "+valor+" en su cuenta");
    }
}
public static void retirar(int valur){
    if (valur < 0 ) {
        System.out.println("----------error----------");
        System.out.println("usted no puede retirar una cantidad inferior a 0");
    }
     if (valur > saldo) {
        System.out.println("----------error----------");
        System.out.println("usted no puede retirar una cantidad superior a su saldo");
    }
    else{
        saldo -= valur;
        System.out.println("se retiro: "+valur+" en su cuenta");
    }
}

public static void main(String[] args) {
    Siete st = new Siete();
    Scanner valor = new Scanner(System.in);
    
    int depositar = 0;
    int retirar = 0;
    int value =0;

    do {
    System.out.println("que desea haere el ususario? \n 1.depositar \n 2.retirar \n 3.mostrar el saldo \n 4.para salir ");
    value = valor.nextInt();
    switch (value) {
    case 1:
        System.out.println("___________________ depositar ___________________");
        System.out.println("su sald0 =");
        System.out.println("¿que tanto desea depositar?");
        depositar = valor.nextInt();
        depositar(depositar);

    break;
    case 2:
        System.out.println("___________________ retirar ___________________");
        System.out.println("su sald0 =");
        System.out.println("¿que tanto desea retirar?");
        retirar = valor.nextInt();
        retirar(retirar);       

    break;
    case 3:
        System.out.println("___________________ saldo disponible ___________________");
        System.out.println("su saldo es de :"+st.getSaldo());
    break;
    case 4:
        System.out.println("chao");
    break;
    default:
    break;
    }
    } while (value != 4);

}
}
