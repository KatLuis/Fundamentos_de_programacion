using System;

class Problema015 {
    static void Main() {
        Console.Write("Numero: ");
        int n = int.Parse(Console.ReadLine());
        string r = (n % 2 == 0) ? "PAR" : "IMPAR";
        Console.WriteLine("Resultado: " + r);
    }
}
