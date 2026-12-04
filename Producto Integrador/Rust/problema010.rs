use std::io::{self, Write};

fn main() {
    const HORA: i32 = 3600;
    const MINUTO: i32 = 60;
    let mut entrada = String::new();
    print!("Tiempo en segundos: ");
    io::stdout().flush().unwrap();
    io::stdin().read_line(&mut entrada).unwrap();
    let mut t: i32 = entrada.trim().parse().unwrap();

    let h = t / HORA;
    t %= HORA;
    let m = t / MINUTO;
    let s = t % MINUTO;
    println!("Horas: {}", h);
    println!("Minutos: {}", m);
    println!("Segundos: {}", s);
}
