import java.util.Scanner;

public class Problema014 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Numero: ");
        int n = sc.nextInt();
        String r;
        if (n % 3 == 0 && n % 5 == 0) {
            r = "SI ES MULTIPLO DE 3 Y 5";
        } else {
            r = "NO ES MULTIPLO DE 3 Y 5";
        }
        System.out.println("Resultado: " + r);
    }
}
