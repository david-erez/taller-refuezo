/* 6. Calculadora de edad exacta
Pide al usuario su fecha de nacimiento (día, mes, año) y calcula su edad actual exacta (años, meses y días).
Estructuras: manejo de fechas, condicionales, operaciones aritméticas. */

import java.util.Scanner;

import javax.swing.JOptionPane;

public class Seis {
public static int dia(int value)
{
return value;

}
public static int mes(int value)
{
return 0;
}
public static int año(int value)
{
    int año = 2025;
    int result = año - value;
return 0;

}
public static void main(String[] args)
{
String dias = JOptionPane.showInputDialog(null,"ingrese el dia en el que nacio");
int diasInt = Integer.parseInt(dias);
dia(diasInt);
String meses = JOptionPane.showInputDialog(null,"ingrese el mes en el que nacio");
String años = JOptionPane.showInputDialog(null,"ingrese el año en el que nacio");

    }
}


