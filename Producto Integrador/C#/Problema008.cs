using System;

class Problema008 {
    static void Main() {
        Console.Write("Capital: ");
        double c = double.Parse(Console.ReadLine());
        Console.Write("Tasa de interes: ");
        double r = double.Parse(Console.ReadLine());
        Console.Write("Tiempo: ");
        double t = double.Parse(Console.ReadLine());
        double m = Math.Pow(1 + r / 100.0, t) * c;
        double i = m - c;
        Console.WriteLine("Interes: " + i);
        Console.WriteLine("Monto: " + m);
    }
}
