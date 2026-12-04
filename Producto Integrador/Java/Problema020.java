import java.util.Scanner;

public class Problema020 {
    public static void main(String[] args) {
        final double D1 = 0.1, D2 = 0.2, D3 = 0.3, IGV = 0.19;
        Scanner sc = new Scanner(System.in);
        System.out.print("Consumo: ");
        double c = sc.nextDouble();
        double m_d;
        if (c <= 100) {
            m_d = c * D1;
        } else if (c <= 200) {
            m_d = c * D2;
        } else {
            m_d = c * D3;
        }
        double m_igv = (c - m_d) * IGV;
        double p = c - m_d + m_igv;
        System.out.println("Monto descuento: " + m_d);
        System.out.println("Impuesto IGV: " + m_igv);
        System.out.println("Importe a pagar: " + p);
    }
}
