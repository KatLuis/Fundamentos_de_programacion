use std::io::{self, Write};

fn main() {
    let mut entrada = String::new();
    print!("Caracter: ");
    io::stdout().flush().unwrap();
    io::stdin().read_line(&mut entrada).unwrap();
    let c = entrada.trim().chars().next().unwrap();

    let mut r = "NO ES VOCAL";
    if c == 'a' || c == 'A' { r = "ES VOCAL"; }
    if c == 'e' || c == 'E' { r = "ES VOCAL"; }
    if c == 'i' || c == 'I' { r = "ES VOCAL"; }
    if c == 'o' || c == 'O' { r = "ES VOCAL"; }
    if c == 'u' || c == 'U' { r = "ES VOCAL"; }
    println!("Resultado: {}", r);
}
