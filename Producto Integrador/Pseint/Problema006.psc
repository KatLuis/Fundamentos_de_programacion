Proceso Problema006
    Definir n, r, ni Como Entero;
    Escribir "Numero: ";
    Leer n;
    r <- n mod 10;
    n <- trunc(n / 10);
    ni <- r * 10;

    r <- n mod 10;
    n <- trunc(n / 10);
    ni <- (ni + r) * 10;

    r <- n mod 10;
    n <- trunc(n / 10);
    ni <- (ni + r) * 10;

    r <- n mod 10;
    n <- trunc(n / 10);
    ni <- (ni + r) * 10;

    ni <- ni + n;
    Escribir "Inverso: ", ni;
FinProceso
