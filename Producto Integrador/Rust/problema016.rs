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

    let m = if n1 > n2 && n1 > n3 {
        n1
    } else if n2 > n1 && n2 > n3 {
        n2
    } else {
        n3
    };
    println!("Mayor: {}", m);
}
