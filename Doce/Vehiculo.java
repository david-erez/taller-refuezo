package Doce;
/* 12. Clase Vehículo
Crea una clase Vehículo con atributos: marca, modelo y velocidad. Agrega métodos acelerar() y frenar() que modifiquen la velocidad.
Conceptos: atributos, encapsulamiento. */

import java.util.Scanner;

import once.Persona;

public class Vehiculo {
    private String marca;
    private String modelo;
    private int velocidad;
    public String getMarca() {
        return modelo;
    }
    public void setMarca(String modelo) {
        this.modelo = modelo;
    }
    public String getModelo() {
        return modelo;
    }
    public void setModelo(String modelo) {
        this.modelo = modelo;
    }
    public int getVelocidad() {
        return velocidad;
    }
    public void setVelocidad(int velocidad) {
        this.velocidad = velocidad;
    }
    public void acelerar(){
    int velocidadRandom = (int)(Math.random()*velocidad);
    System.out.println("el vehiculo del "+marca+"acelero y va a una velocidad de"+velocidadRandom);
    }
    public void frenar(){
    int velocidadRandom = (int)(Math.random()*velocidad);
    System.out.println("el vehiculo del "+marca+" freno y va a una velocidad de"+velocidadRandom);
    }
public static void main(String[] args) {
    Vehiculo vj = new Vehiculo();
    System.out.println("vheiculo defectuoso");
    Scanner valor = new Scanner(System.in);
    System.out.println("ingrese la marca de el vheiculo");
    String marca = valor.nextLine();
    System.out.println("ingrese el modelo:");
    String modelo = valor.nextLine();
    vj.setModelo(modelo);
    vj.setMarca(marca);
    System.err.println("ingrese la velocidad maxima de su vheiculo");  
    Scanner val= new Scanner(System.in);
    vj.setVelocidad(val.nextInt());  
    vj.acelerar();
    vj.frenar();
}
}
