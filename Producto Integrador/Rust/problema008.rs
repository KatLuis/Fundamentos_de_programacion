use std::io::{self, Write};

fn main() {
    let mut entrada = String::new();
    print!("Capital: ");
    io::stdout().flush().unwrap();
    io::stdin().read_line(&mut entrada).unwrap();
    let c: f64 = entrada.trim().parse().unwrap();

    entrada.clear();
    print!("Tasa de interes: ");
    io::stdout().flush().unwrap();
    io::stdin().read_line(&mut entrada).unwrap();
    let r: f64 = entrada.trim().parse().unwrap();

    entrada.clear();
    print!("Tiempo: ");
    io::stdout().flush().unwrap();
    io::stdin().read_line(&mut entrada).unwrap();
    let t: f64 = entrada.trim().parse().unwrap();

    let m = (1.0 + r / 100.0).powf(t) * c;
    let i = m - c;
    println!("Interes: {}", i);
    println!("Monto: {}", m);
}
