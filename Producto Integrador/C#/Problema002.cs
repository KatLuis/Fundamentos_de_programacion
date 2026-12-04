using System;

class Problema002 {
    static void Main() {
        Console.Write("Numero 1: ");
        int n1 = int.Parse(Console.ReadLine());
        Console.Write("Numero 2: ");
        int n2 = int.Parse(Console.ReadLine());
        int c = n1 / n2;
        int r = n1 % n2;
        Console.WriteLine("Cociente: " + c);
        Console.WriteLine("Residuo: " + r);
    }
}
