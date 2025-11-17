package tres;

import java.util.ArrayList;
import java.util.Scanner;

public class Promedio {

/*  3. Promedio de calificaciones
Pide al usuario las calificaciones de varios estudiantes (cantidad determinada por el usuario). Calcula y muestra el promedio general y cuántos están por encima del promedio.
Estructuras: bucle for, listas, condicionales. */
public  void studiantes(){
Scanner sc = new Scanner(System.in);
Scanner nombre = new Scanner(System.in);
 
ArrayList<Estudiante> students = new ArrayList<>();
    ArrayList<Double> notas = new ArrayList<>();
int cantidad;
System.out.println("cuantos estudiandiantes va a ingresar?");
cantidad = sc.nextInt();


int counter = 1;

    for (int i = 0; i < cantidad; i++) {
        
        System.out.print("Ingrese el nombre de el estudiante "+counter+": " );
        counter ++;
        String id = nombre.nextLine();

        System.out.println("cuantos notas va a ingresar?");
        int cantidad2 = sc.nextInt();
        
    for (int j = 0; j < cantidad2; j++) {
            System.out.print("Ingrese una nota: ");
            notas.add(sc.nextDouble());
    }
        students.add(new Estudiante(id,notas));
    

    }
    for (Estudiante e : students) {
    e.notas();
    System.out.println();
}

};

public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
Promedio pm = new Promedio();
pm.studiantes();


    
}
}
    
