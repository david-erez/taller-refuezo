package Veinte;
/* 20. Reloj Digital
Crea una clase Reloj con atributos hora, minuto y segundo. Incluye métodos para incrementar segundos y mostrar la hora formateada correctamente.
Conceptos: encapsulamiento, validación de datos.
 */


public class Reloj {
    private int hora;
    private int minuto;
    private int segundo;

    public Reloj(int hora, int minuto, int segundo) {
        setHora(hora);
        setMinuto(minuto);
        setSegundo(segundo);
    }

    public int getHora() { return hora; }
    public int getMinuto() { return minuto; }
    public int getSegundo() { return segundo; }

    public void setHora(int hora) {
        if (hora < 0 || hora > 23) throw new IllegalArgumentException("Hora debe estar entre 0 y 23");
        this.hora = hora;
    }

    public void setMinuto(int minuto) {
        if (minuto < 0 || minuto > 59) throw new IllegalArgumentException("Minuto debe estar entre 0 y 59");
        this.minuto = minuto;
    }

    public void setSegundo(int segundo) {
        if (segundo < 0 || segundo > 59) throw new IllegalArgumentException("Segundo debe estar entre 0 y 59");
        this.segundo = segundo;
    }

    public void incrementarSegundos() {
        segundo++;
        if (segundo >= 60) {
            segundo = 0;
            incrementarMinutos();
        }
    }

    private void incrementarMinutos() {
        minuto++;
        if (minuto >= 60) {
            minuto = 0;
            incrementarHoras();
        }
    }

    private void incrementarHoras() {
        hora++;
        if (hora >= 24) hora = 0;
    }

    public String mostrarHoraFormateada() {
        return String.format("%02d:%02d:%02d", hora, minuto, segundo);
    }

    public static void main(String[] args) {
        Reloj r = new Reloj(23, 59, 58);
        System.out.println(r.mostrarHoraFormateada());
        r.incrementarSegundos();
        System.out.println(r.mostrarHoraFormateada());
        r.incrementarSegundos();
        System.out.println(r.mostrarHoraFormateada());
    }
}