use std::io::{self, Write};

fn main() {
    let mut entrada = String::new();
    print!("Numero 1: ");
    io::stdout().flush().unwrap();
    io::stdin().read_line(&mut entrada).unwrap();
    let n1: i32 = entrada.trim().parse().unwrap();

    entrada.clear();
    print!("Numero 2: ");
    io::stdout().flush().unwrap();
    io::stdin().read_line(&mut entrada).unwrap();
    let n2: i32 = entrada.trim().parse().unwrap();

    entrada.clear();
    print!("Numero 3: ");
    io::stdout().flush().unwrap();
    io::stdin().read_line(&mut entrada).unwrap();
    let n3: i32 = entrada.trim().parse().unwrap();

    let mayor = n1.max(n2).max(n3);
    let menor = n1.min(n2).min(n3);
    let inter = (n1 + n2 + n3) - (mayor + menor);

    println!("Menor: {}", menor);
    println!("Intermedio: {}", inter);
    println!("Mayor: {}", mayor);
}
