using System;

class Problema020 {
    static void Main() {
        const double D1 = 0.1, D2 = 0.2, D3 = 0.3, IGV = 0.19;
        Console.Write("Consumo: ");
        double c = double.Parse(Console.ReadLine());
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
        Console.WriteLine("Monto descuento: " + m_d);
        Console.WriteLine("Impuesto IGV: " + m_igv);
        Console.WriteLine("Importe a pagar: " + p);
    }
}
