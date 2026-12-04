import java.util.Scanner;

public class Problema009 {
    public static void main(String[] args) {
        final double PI = 3.14159;
        Scanner sc = new Scanner(System.in);
        System.out.print("Radio: ");
        double r = sc.nextDouble();
        double a = PI * Math.pow(r, 2);
        System.out.println("Area: " + a);
    }
}
