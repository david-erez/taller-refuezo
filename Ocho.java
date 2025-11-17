/* 8. Buscar el valor máximo y mínimo
Pide n números al usuario y determina el mayor y el menor de todos.
Estructuras: bucle for, comparaciones, acumuladores. */

import java.util.Scanner;

public class Ocho { 

public static void calcula(int value){
    Scanner pre = new Scanner(System.in);

    int[] array = new int[value];
for (int i = 0; i < value; i++) {
    System.out.println("ingrese un nuevo numero:");
    array[i] = pre.nextInt();
    int mayor =  array[0];
    int menor = array[0];

    for (int j = 0; j < array.length; j++) {
        if (array[i] > mayor) {
            mayor = array[i];
        }
        if (array[i] < menor) {
            menor = array[i];
        }
    }
System.out.println("el numero mayor es:"+mayor);
System.out.println("el nuemro menor es:"+menor);

}
}

public static void main(String[] args) {
    Scanner pregunta = new Scanner(System.in);
    System.out.println("ingrese reguero de numeros hasta que se sienta satisfecho, despues se determinara cual es el menor y cual es el menor");
    System.out.println("pero primero digame cuantos piensa ingresar?");
    calcula(pregunta.nextInt());
}


}
