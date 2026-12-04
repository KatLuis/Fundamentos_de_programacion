using System;

class Problema007 {
    static void Main() {
        Console.Write("Numero: ");
        int n = int.Parse(Console.ReadLine());
        int s = (n * (n + 1)) / 2;
        Console.WriteLine("Suma: " + s);
    }
}
