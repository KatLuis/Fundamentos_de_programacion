use std::io::{self, Write};

fn main() {
    let mut entrada = String::new();
    print!("Numero: ");
    io::stdout().flush().unwrap();
    io::stdin().read_line(&mut entrada).unwrap();
    let mut n: i32 = entrada.trim().parse().unwrap();

    let mut r = n % 10;
    n /= 10;
    let mut ni = r * 10;

    r = n % 10;
    n /= 10;
    ni = (ni + r) * 10;

    r = n % 10;
    n /= 10;
    ni = (ni + r) * 10;

    r = n % 10;
    n /= 10;
    ni = (ni + r) * 10;

    ni += n;
    println!("Inverso: {}", ni);
}
