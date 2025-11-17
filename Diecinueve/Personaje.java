package Diecinueve;/* 
19. Juego de Personajes
Crea una clase Personaje con atributos: nombre, vida y poder. Implementa un método atacar() que descuente puntos de vida a otro personaje. Simula una batalla entre dos */
public class Personaje {
    
    private String nombre;
    private int vida;
    private int poder;
    
    public Personaje(String nombre, int vida, int poder) {
        this.nombre = nombre;
        this.vida = vida;
        this.poder = poder;
    }

    private void atacar(Personaje nanicuca){
        System.out.println(this.nombre+" ataco sin niguna razon a "+nanicuca.nombre);
        System.out.println(nanicuca.nombre+" pierde una cantidad absurda de vida");
    int ataque = nanicuca.vida - this.poder;
        System.out.println("vida: "+ataque);
    }
public static void main(String[] args) {
    Personaje p1 = new Personaje("jose ", 100, 100);
    Personaje p2 = new Personaje("carlos ", 100, 100);

    p1.atacar(p2);
}

    }

