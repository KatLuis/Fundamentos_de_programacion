using System;

class Problema003 {
    static void Main() {
        Console.Write("Valor de venta: ");
        double vv = double.Parse(Console.ReadLine());
        double igv = vv * 0.19;
        double pv = vv + igv;
        Console.WriteLine("IGV: " + igv);
        Console.WriteLine("Precio de venta: " + pv);
    }
}
