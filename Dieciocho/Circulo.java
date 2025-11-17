package Dieciocho;

public class Circulo extends Figura {
   
 private double radio;


public double getRadio()
{
    return radio;
}


public void setRadio(double radio)
{
    this.radio = radio;
}
@Override
public void calcularArea() {
   double area = Math.PI * radio * radio;
    System.out.println("el area de el circulo es: "+ area);
}
    
}
