using System;

class Problema019 {
    static void Main() {
        const double D1 = 0.1, D2 = 0.2, IGV = 0.19;
        Console.Write("Consumo: ");
        double c = double.Parse(Console.ReadLine());
        double m_d = (c <= 100) ? c * D1 : c * D2;
        double m_igv = (c - m_d) * IGV;
        double p = c - m_d + m_igv;
        Console.WriteLine("Monto descuento: " + m_d);
        Console.WriteLine("Impuesto IGV: " + m_igv);
        Console.WriteLine("Importe a pagar: " + p);
    }
}
