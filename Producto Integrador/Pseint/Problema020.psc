Proceso Problema020
    Definir D1, D2, D3, IGV, c, m_d, m_igv, p Como Real;
    D1 <- 0.1;
    D2 <- 0.2;
    D3 <- 0.3;
    IGV <- 0.19;
    Escribir "Consumo: ";
    Leer c;
    Si c <= 100 Entonces
        m_d <- c * D1;
    SiNo
        Si c <= 200 Entonces
            m_d <- c * D2;
        SiNo
            m_d <- c * D3;
        FinSi
    FinSi
    m_igv <- (c - m_d) * IGV;
    p <- c - m_d + m_igv;
    Escribir "Monto descuento: ", m_d;
    Escribir "Impuesto IGV: ", m_igv;
    Escribir "Importe a pagar: ", p;
FinProceso
