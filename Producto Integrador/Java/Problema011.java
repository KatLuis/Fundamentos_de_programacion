import java.util.Scanner;

public class Problema011 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Numero 1: ");
        int n1 = sc.nextInt();
        System.out.print("Numero 2: ");
        int n2 = sc.nextInt();
        int m = 0;
        if (n1 > n2) m = n1;
        if (n2 > n1) m = n2;
        System.out.println("Mayor: " + m);
    }
}
