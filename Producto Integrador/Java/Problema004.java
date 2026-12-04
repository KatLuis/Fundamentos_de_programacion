import java.util.Scanner;

public class Problema004 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Base: ");
        int a = sc.nextInt();
        System.out.print("Exponente: ");
        int n = sc.nextInt();
        int p = (int) Math.pow(a, n);
        System.out.println("Potencia: " + p);
    }
}
