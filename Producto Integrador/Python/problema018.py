n1 = int(input("Numero 1: "))
n2 = int(input("Numero 2: "))
n3 = int(input("Numero 3: "))

mayor = max(n1, n2, n3)
menor = min(n1, n2, n3)
inter = (n1 + n2 + n3) - (mayor + menor)

print("Menor:", menor)
print("Intermedio:", inter)
print("Mayor:", mayor)
