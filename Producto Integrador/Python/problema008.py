c = float(input("Capital: "))
r = float(input("Tasa de interes: "))
t = float(input("Tiempo: "))
m = ((1 + r / 100) ** t) * c
i = m - c
print("Interes:", i)
print("Monto:", m)
