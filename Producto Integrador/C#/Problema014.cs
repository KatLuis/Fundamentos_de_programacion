using System;

class Problema014 {
    static void Main() {
        Console.Write("Numero: ");
        int n = int.Parse(Console.ReadLine());
        string r;
        if (n % 3 == 0 && n % 5 == 0) {
            r = "SI ES MULTIPLO DE 3 Y 5";
        } else {
            r = "NO ES MULTIPLO DE 3 Y 5";
        }
        Console.WriteLine("Resultado: " + r);
    }
}
