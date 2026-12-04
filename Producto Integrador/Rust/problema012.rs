use std::io::{self, Write};

fn main() {
    let mut entrada = String::new();
    print!("Numero: ");
    io::stdout().flush().unwrap();
    io::stdin().read_line(&mut entrada).unwrap();
    let n: i32 = entrada.trim().parse().unwrap();

    let mut r = "";
    if n > 0 { r = "POSITIVO"; }
    if n < 0 { r = "NEGATIVO"; }
    if n == 0 { r = "NEUTRO"; }
    println!("Resultado: {}", r);
}
