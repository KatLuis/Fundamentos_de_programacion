import java.util.Scanner;

public class Problema007 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Numero: ");
        int n = sc.nextInt();
        int s = (n * (n + 1)) / 2;
        System.out.println("Suma: " + s);
    }
}
