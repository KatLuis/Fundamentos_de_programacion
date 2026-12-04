D1 = 0.1
D2 = 0.2
IGV = 0.19
c = float(input("Consumo: "))
m_d = c * D1 if c <= 100 else c * D2
m_igv = (c - m_d) * IGV
p = c - m_d + m_igv
print("Monto descuento:", m_d)
print("Impuesto IGV:", m_igv)
print("Importe a pagar:", p)
