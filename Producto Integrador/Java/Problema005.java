import java.util.Scanner;

public class Problema005 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Numero: ");
        double a = sc.nextDouble();
        System.out.print("Indice: ");
        double n = sc.nextDouble();
        double r = Math.pow(a, 1.0 / n);
        System.out.println("Raiz: " + r);
    }
}
