n1 = int(input("Numero 1: "))
n2 = int(input("Numero 2: "))
n3 = int(input("Numero 3: "))
if n1 > n2 and n1 > n3:
    m = n1
elif n2 > n1 and n2 > n3:
    m = n2
else:
    m = n3
print("Mayor:", m)
