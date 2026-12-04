Proceso Problema010
    Definir HORA, MINUTO, t, h, m, s Como Entero;
    HORA <- 3600;
    MINUTO <- 60;
    Escribir "Tiempo en segundos: ";
    Leer t;
    h <- trunc(t / HORA);
    t <- t mod HORA;
    m <- trunc(t / MINUTO);
    s <- t mod MINUTO;
    Escribir "Horas: ", h;
    Escribir "Minutos: ", m;
    Escribir "Segundos: ", s;
FinProceso
