using System;

class Problema013 {
    static void Main() {
        Console.Write("Caracter: ");
        char c = Console.ReadLine()[0];
        string r = "NO ES VOCAL";
        if (c == 'a' || c == 'A') r = "ES VOCAL";
        if (c == 'e' || c == 'E') r = "ES VOCAL";
        if (c == 'i' || c == 'I') r = "ES VOCAL";
        if (c == 'o' || c == 'O') r = "ES VOCAL";
        if (c == 'u' || c == 'U') r = "ES VOCAL";
        Console.WriteLine("Resultado: " + r);
    }
}
