package Dieciocho;

public class Cuadrado extends Figura {
private double lado1;
private double lado2;
public double getLado1() {
    return lado1;
}
public void setLado1(double lado1) {
    this.lado1 = lado1;
}
public double getLado2() {
    return lado2;
}
public void setLado2(double lado2) {
    this.lado2 = lado2;
}
@Override
public void calcularArea() {
double resultado = 0;
resultado = lado1 * lado2;
System.out.println("el resultado de el area de el cuadrado es de :"+resultado);
}


    
}
