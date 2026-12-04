import java.util.Scanner;

public class Problema016 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Numero 1: ");
        int n1 = sc.nextInt();
        System.out.print("Numero 2: ");
        int n2 = sc.nextInt();
        System.out.print("Numero 3: ");
        int n3 = sc.nextInt();
        int m;
        if (n1 > n2 && n1 > n3) {
            m = n1;
        } else if (n2 > n1 && n2 > n3) {
            m = n2;
        } else {
            m = n3;
        }
        System.out.println("Mayor: " + m);
    }
}
