use std::io::{self, Write};

fn main() {
    let mut entrada = String::new();
    print!("Numero: ");
    io::stdout().flush().unwrap();
    io::stdin().read_line(&mut entrada).unwrap();
    let a: f64 = entrada.trim().parse().unwrap();

    entrada.clear();
    print!("Indice: ");
    io::stdout().flush().unwrap();
    io::stdin().read_line(&mut entrada).unwrap();
    let n: f64 = entrada.trim().parse().unwrap();

    let r = a.powf(1.0 / n);
    println!("Raiz: {}", r);
}
