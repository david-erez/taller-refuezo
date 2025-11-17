/* 5. Adivina el número
Genera un número aleatorio del 1 al 50. El usuario debe adivinarlo, recibiendo mensajes como 'más alto' o 'más bajo' hasta acertar.
Estructuras: bucle while, condicionales.
 */

import java.util.Scanner;

public class Cinco {
        static int numeberRandim=(int) (Math.random() *(50 - 1 + 1 )+1);
        

    public static void comos(int value){
        System.out.println(numeberRandim);
        Scanner sc = new Scanner(System.in);
do{             
    if (value > numeberRandim) {
        String [] none = {"mas bajito","un poco mas abajo","cerca"};
        int logitud = none.length;
        int indice = (int)(Math.random()*logitud );
        String set = none[indice];
        System.out.println(set);
        }
    if (value < numeberRandim) {
        System.out.println("mas alto");
        }
        System.out.print("ingrese otro numero: ");
        value = sc.nextInt();
}while(value != numeberRandim);
    System.out.println("exelente, usted acerto se merece un pico por esa geta");


}
    public static void main(String[] args) {
     
        System.out.println("-----------adivine--el--nuemero----------");
        System.out.println("--------------del 1 a 50----------------");
        Scanner select = new Scanner(System.in);
        comos(select.nextInt());
    }
    
}
