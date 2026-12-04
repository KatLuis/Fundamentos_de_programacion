import java.util.Scanner;

public class Problema010 {
    public static void main(String[] args) {
        final int HORA = 3600;
        final int MINUTO = 60;
        Scanner sc = new Scanner(System.in);
        System.out.print("Tiempo en segundos: ");
        int t = sc.nextInt();
        int h = t / HORA;
        t = t % HORA;
        int m = t / MINUTO;
        int s = t % MINUTO;
        System.out.println("Horas: " + h);
        System.out.println("Minutos: " + m);
        System.out.println("Segundos: " + s);
    }
}
