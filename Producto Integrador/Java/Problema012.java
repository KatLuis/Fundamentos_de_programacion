import java.util.Scanner;

public class Problema012 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Numero: ");
        int n = sc.nextInt();
        String r = "";
        if (n > 0) r = "POSITIVO";
        if (n < 0) r = "NEGATIVO";
        if (n == 0) r = "NEUTRO";
        System.out.println("Resultado: " + r);
    }
}
