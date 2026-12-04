using System;

class Problema016 {
    static void Main() {
        Console.Write("Numero 1: ");
        int n1 = int.Parse(Console.ReadLine());
        Console.Write("Numero 2: ");
        int n2 = int.Parse(Console.ReadLine());
        Console.Write("Numero 3: ");
        int n3 = int.Parse(Console.ReadLine());
        int m;
        if (n1 > n2 && n1 > n3) {
            m = n1;
        } else if (n2 > n1 && n2 > n3) {
            m = n2;
        } else {
            m = n3;
        }
        Console.WriteLine("Mayor: " + m);
    }
}
