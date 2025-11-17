package Dieciocho;
public class Triangulo extends Figura{
private double base;
private double altura;
public Triangulo(double base, double altura) {
    this.base = base;
    this.altura = altura;
}
@Override
public void calcularArea() {
 double resultado = (base * altura) / 2; 
 System.out.println("el area de el triangulo es: "+resultado);
}


}