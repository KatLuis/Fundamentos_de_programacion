using System;

class Problema005 {
    static void Main() {
        Console.Write("Numero: ");
        double a = double.Parse(Console.ReadLine());
        Console.Write("Indice: ");
        double n = double.Parse(Console.ReadLine());
        double r = Math.Pow(a, 1.0 / n);
        Console.WriteLine("Raiz: " + r);
    }
}
