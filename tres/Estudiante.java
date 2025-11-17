package tres;

import java.util.ArrayList;

public class Estudiante {
    public String id;
    public ArrayList<Double> notas = new ArrayList<>();
    public Estudiante(String id, ArrayList<Double> notas) {
        this.id = id;
        this.notas = notas;
    } 

    public double promedio(){
        double sum =0;
        for (Double n : notas) {
            sum += n;
        }
        return sum / notas.size();

    }
    public void notas(){
        int promedioBase = 3;
        System.out.println("notas de el estudiante "+ id);
        for (Double double1 : notas) {
            System.out.println("*"+double1);
        }
        System.out.println("el promedio "+promedioBase);
        if (promedio()<=promedioBase) {
            System.out.println("el promedio del"+id+" estudiante es bajo "+promedio());
        }
        else{
            System.out.println("el promedio del"+id+" estudiante es alto "+promedio());

        }
    }    
    
}