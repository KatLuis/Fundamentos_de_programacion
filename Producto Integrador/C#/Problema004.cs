using System;

class Problema004 {
    static void Main() {
        Console.Write("Base: ");
        int a = int.Parse(Console.ReadLine());
        Console.Write("Exponente: ");
        int n = int.Parse(Console.ReadLine());
        int p = (int)Math.Pow(a, n);
        Console.WriteLine("Potencia: " + p);
    }
}
