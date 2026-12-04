use std::io::{self, Write};

fn main() {
    let mut entrada = String::new();
    print!("Numero: ");
    io::stdout().flush().unwrap();
    io::stdin().read_line(&mut entrada).unwrap();
    let n: i32 = entrada.trim().parse().unwrap();

    let r = if n % 2 == 0 { "PAR" } else { "IMPAR" };
    println!("Resultado: {}", r);
}
