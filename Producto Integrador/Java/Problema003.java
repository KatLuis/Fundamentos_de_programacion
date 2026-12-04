import java.util.Scanner;

public class Problema003 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Valor de venta: ");
        double vv = sc.nextDouble();
        double igv = vv * 0.19;
        double pv = vv + igv;
        System.out.println("IGV: " + igv);
        System.out.println("Precio de venta: " + pv);
    }
}
