use std::io::{self, Write};

fn main() {
    let mut entrada = String::new();
    print!("Numero: ");
    io::stdout().flush().unwrap();
    io::stdin().read_line(&mut entrada).unwrap();
    let n: i32 = entrada.trim().parse().unwrap();

    let r = if n % 3 == 0 && n % 5 == 0 {
        "SI ES MULTIPLO DE 3 Y 5"
    } else {
        "NO ES MULTIPLO DE 3 Y 5"
    };
    println!("Resultado: {}", r);
}
