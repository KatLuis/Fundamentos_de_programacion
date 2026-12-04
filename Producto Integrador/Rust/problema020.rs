use std::io::{self, Write};

fn main() {
    const D1: f64 = 0.1;
    const D2: f64 = 0.2;
    const D3: f64 = 0.3;
    const IGV: f64 = 0.19;
    let mut entrada = String::new();
    print!("Consumo: ");
    io::stdout().flush().unwrap();
    io::stdin().read_line(&mut entrada).unwrap();
    let c: f64 = entrada.trim().parse().unwrap();

    let m_d = if c <= 100.0 {
        c * D1
    } else if c <= 200.0 {
        c * D2
    } else {
        c * D3
    };
    let m_igv = (c - m_d) * IGV;
    let p = c - m_d + m_igv;
    println!("Monto descuento: {}", m_d);
    println!("Impuesto IGV: {}", m_igv);
    println!("Importe a pagar: {}", p);
}
