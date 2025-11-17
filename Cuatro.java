
/* 
4. Tabla de multiplicar con formato
Solicita un número y muestra su tabla de multiplicar del 1 al 10, formateada en columnas.
Estructuras: bucle for, operaciones aritméticas, formato de salida.

 */

import java.util.Scanner;

public class Cuatro {
public static void multi(int value){
    int num = 11;
    for (int i = 1; i < num; i++) {
       int quieto =value *  i;
        System.out.println(value+"*"+i +"="+quieto );
       
    }
}
public static void main(String[] args) {
    Scanner  sc = new Scanner(System.in);
    
    System.out.println("ingrese un numero para calculara la tablas tablas de multiplicar de este hasta 10");

    multi(sc.nextInt());
    }

    
     
    




























}    

