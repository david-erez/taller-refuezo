import java.util.Scanner;

public class Uno {

    public static void mostrarNumeros(int value1, int value3) {
        int counter = 0;
        if (value1 <= 0 || value3 <= 0) {
        System.out.println("no se permiten numeros inferiores a 0 iguales a 0");
        } else {
            if (value1 < value3) {
                System.out.println("num inicio " + value1);
                System.out.println("num fin " + value3);

                while (value1 <= value3) {
                    counter = value1++;
                    boolean esPrimo = true;

                    for (int i = 2; i <= Math.sqrt(counter); i++) {
                        if (counter % i == 0) {
                            esPrimo = false;
                            break;
                        }
                    }

                    if (esPrimo && counter > 1) {
                        System.out.println(counter + " es primo");
                    } else {
                        System.out.println(counter + " no es primo");
                    }
                }
            }
        }
    }

    public static void main(String[] args) {
        Scanner cs = new Scanner(System.in);
        System.out.println("ingrese dos numeros un numero de inicio y el otro de fin :");
        mostrarNumeros(cs.nextInt(), cs.nextInt());
    }
}
