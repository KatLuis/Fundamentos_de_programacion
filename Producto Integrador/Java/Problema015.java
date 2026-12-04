import java.util.Scanner;

public class Problema015 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Numero: ");
        int n = sc.nextInt();
        String r = (n % 2 == 0) ? "PAR" : "IMPAR";
        System.out.println("Resultado: " + r);
    }
}
