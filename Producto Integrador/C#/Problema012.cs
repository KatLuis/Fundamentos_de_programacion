using System;

class Problema012 {
    static void Main() {
        Console.Write("Numero: ");
        int n = int.Parse(Console.ReadLine());
        string r = "";
        if (n > 0) r = "POSITIVO";
        if (n < 0) r = "NEGATIVO";
        if (n == 0) r = "NEUTRO";
        Console.WriteLine("Resultado: " + r);
    }
}
