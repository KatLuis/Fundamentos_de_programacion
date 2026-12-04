import java.util.Scanner;

public class Problema013 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Caracter: ");
        char c = sc.next().charAt(0);
        String r = "NO ES VOCAL";
        if (c == 'a' || c == 'A') r = "ES VOCAL";
        if (c == 'e' || c == 'E') r = "ES VOCAL";
        if (c == 'i' || c == 'I') r = "ES VOCAL";
        if (c == 'o' || c == 'O') r = "ES VOCAL";
        if (c == 'u' || c == 'U') r = "ES VOCAL";
        System.out.println("Resultado: " + r);
    }
}
