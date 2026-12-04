use std::io::{self, Write};

fn main() {
    const PI: f64 = 3.14159;
    let mut entrada = String::new();
    print!("Radio: ");
    io::stdout().flush().unwrap();
    io::stdin().read_line(&mut entrada).unwrap();
    let r: f64 = entrada.trim().parse().unwrap();

    let a = PI * r.powi(2);
    println!("Area: {}", a);
}
