package Veintitres;

import java.util.Scanner;

/* 
23. Simulación de un sistema de colas
Simula una fila en una tienda o banco. Cada cliente tiene un tiempo de atención aleatorio. Muestra el tiempo total de espera y el tiempo promedio por cliente.
Conceptos: colas, bucles, acumuladores, aleatoriedad. */

public class Fila {
public void preguntarFila(){
    System.out.println("");
}
public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
int valor = 0;
do {
    

int valorAndom = (int)(Math.random() *(60 - 1 + 1 )+1);
int valorAndomo = (int)(Math.random() *(60 - 1 + 1 )+1);


System.out.println("esta atrapado en un banco, delante suyo tiene a tres filas.");
System.out.println("1,2,3");
System.out.println("¿cual eliges?");
valor=sc.nextInt();
if (valor == 1) {
    System.out.println("su tiempo de espera es "+valorAndom+" minutos");
    System.out.println("el tiempo promedio por cliente es de "+valorAndomo+" minutos");
}
if (valor == 2) {
    System.out.println("su tiempo de espera es "+valorAndom+" minutos");
    System.out.println("el tiempo promedio por cliente es de "+valorAndomo+" minutos");
}
if (valor == 3) {
    System.out.println("su tiempo de espera es "+valorAndom+" minutos");
    System.out.println("el tiempo promedio por cliente es de "+valorAndomo+" minutos");
}
System.out.println("decide esperar o irse");
System.out.println("4.esperar       5.irse  ");
System.out.println("¿cual eliges?");
valor = sc.nextInt();
if (valor == 4) {
    System.out.println("la fila nunca avanza y los agentes del banco se llevan a todas las personas incluyendote a ti");
}
else{
    System.out.println("te vas y a la salida te encuetras un duende");
}
} while (valor !=5);

}   
}
