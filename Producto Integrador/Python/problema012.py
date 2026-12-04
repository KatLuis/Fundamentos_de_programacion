n = int(input("Numero: "))
r = ""
if n > 0:
    r = "POSITIVO"
if n < 0:
    r = "NEGATIVO"
if n == 0:
    r = "NEUTRO"
print("Resultado:", r)
