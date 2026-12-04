use std::io::{self, Write};

fn main() {
    let mut entrada = String::new();
    print!("Valor de venta: ");
    io::stdout().flush().unwrap();
    io::stdin().read_line(&mut entrada).unwrap();
    let vv: f64 = entrada.trim().parse().unwrap();

    let igv = vv * 0.19;
    let pv = vv + igv;
    println!("IGV: {}", igv);
    println!("Precio de venta: {}", pv);
}
