import java.util.Scanner;

public class Dos {
/* 2. Serie de Fibonacci con límite
Genera los primeros n números de la serie de Fibonacci, donde n es ingresado por el usuario.
Estructuras: bucle for o while, variables acumuladoras. */


public static void calcular(int value){
int a = 0;
int b = 1;
int c = 0;
System.out.println(a);
System.out.println(b);
for (int i = 2; i < value; i++) {
    c = b + a;
    a=b;
    b=c;
System.out.println(b);

}

}


public static void main(String[] args) {
     Scanner cs = new Scanner(System.in);
     System.out.println("ingrese un numero para determinar una secuncia, de acuerdo al numero ingresado");
     calcular(cs.nextInt());
}
}
