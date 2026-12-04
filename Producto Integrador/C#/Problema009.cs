using System;

class Problema009 {
    static void Main() {
        const double PI = 3.14159;
        Console.Write("Radio: ");
        double r = double.Parse(Console.ReadLine());
        double a = PI * Math.Pow(r, 2);
        Console.WriteLine("Area: " + a);
    }
}
