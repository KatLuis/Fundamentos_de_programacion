n = int(input("Numero: "))
r = n % 10
n = n // 10
ni = r * 10

r = n % 10
n = n // 10
ni = (ni + r) * 10

r = n % 10
n = n // 10
ni = (ni + r) * 10

r = n % 10
n = n // 10
ni = (ni + r) * 10

ni = ni + n
print("Inverso:", ni)
