package once;

import java.util.Scanner;

/* 
11. Clase Persona
Crea una clase Persona con atributos: nombre, edad y documento. Implementa un método que indique si la persona es mayor de edad.
Conceptos: encapsulamiento, métodos.
 */
public class Persona {
    private String nombre;
    private byte edad;
public Persona(String nombre, byte edad) {
    this.nombre = nombre;
    this.edad = edad;
}
public void mostrarEdad(){
    if (edad >= 18) 
    {
    System.out.println(nombre+" uested es mayor de edad "+edad);   
    }
    else{
    System.out.println(nombre+" uested tiene "+edad+"vallase");
    }
}
public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

    System.out.println("ingrese su nombre");
    String nombre = sc.nextLine();
    System.out.println("ingrese su edad:");
    byte edad = sc.nextByte();
    Persona persona =new Persona(nombre,edad );
    persona.mostrarEdad();
}
}
