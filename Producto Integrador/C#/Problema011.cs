using System;

class Problema011 {
    static void Main() {
        Console.Write("Numero 1: ");
        int n1 = int.Parse(Console.ReadLine());
        Console.Write("Numero 2: ");
        int n2 = int.Parse(Console.ReadLine());
        int m = 0;
        if (n1 > n2) m = n1;
        if (n2 > n1) m = n2;
        Console.WriteLine("Mayor: " + m);
    }
}
