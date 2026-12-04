D1 = 0.1
D2 = 0.2
D3 = 0.3
IGV = 0.19
c = float(input("Consumo: "))
if c <= 100:
    m_d = c * D1
elif c <= 200:
    m_d = c * D2
else:
    m_d = c * D3
m_igv = (c - m_d) * IGV
p = c - m_d + m_igv
print("Monto descuento:", m_d)
print("Impuesto IGV:", m_igv)
print("Importe a pagar:", p)
