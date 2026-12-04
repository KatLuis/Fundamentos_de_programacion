using System;

class Problema010 {
    static void Main() {
        const int HORA = 3600;
        const int MINUTO = 60;
        Console.Write("Tiempo en segundos: ");
        int t = int.Parse(Console.ReadLine());
        int h = t / HORA;
        t = t % HORA;
        int m = t / MINUTO;
        int s = t % MINUTO;
        Console.WriteLine("Horas: " + h);
        Console.WriteLine("Minutos: " + m);
        Console.WriteLine("Segundos: " + s);
    }
}
