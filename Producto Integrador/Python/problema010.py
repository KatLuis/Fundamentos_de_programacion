HORA = 3600
MINUTO = 60
t = int(input("Tiempo en segundos: "))
h = t // HORA
t = t % HORA
m = t // MINUTO
s = t % MINUTO
print("Horas:", h)
print("Minutos:", m)
print("Segundos:", s)
