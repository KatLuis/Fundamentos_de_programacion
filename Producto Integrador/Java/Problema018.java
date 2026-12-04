import java.util.Scanner;

public class Problema018 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Numero 1: ");
        int n1 = sc.nextInt();
        System.out.print("Numero 2: ");
        int n2 = sc.nextInt();
        System.out.print("Numero 3: ");
        int n3 = sc.nextInt();

        int mayor = (n1 > n2 && n1 > n3) ? n1 : ((n2 > n1 && n2 > n3) ? n2 : n3);
        int menor = (n1 < n2 && n1 < n3) ? n1 : ((n2 < n1 && n2 < n3) ? n2 : n3);
        int inter = (n1 + n2 + n3) - (mayor + menor);

        System.out.println("Menor: " + menor);
        System.out.println("Intermedio: " + inter);
        System.out.println("Mayor: " + mayor);
    }
}
