using System;

class Problema018 {
    static void Main() {
        Console.Write("Numero 1: ");
        int n1 = int.Parse(Console.ReadLine());
        Console.Write("Numero 2: ");
        int n2 = int.Parse(Console.ReadLine());
        Console.Write("Numero 3: ");
        int n3 = int.Parse(Console.ReadLine());

        int mayor = (n1 > n2 && n1 > n3) ? n1 : ((n2 > n1 && n2 > n3) ? n2 : n3);
        int menor = (n1 < n2 && n1 < n3) ? n1 : ((n2 < n1 && n2 < n3) ? n2 : n3);
        int inter = (n1 + n2 + n3) - (mayor + menor);

        Console.WriteLine("Menor: " + menor);
        Console.WriteLine("Intermedio: " + inter);
        Console.WriteLine("Mayor: " + mayor);
    }
}
