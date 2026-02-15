from turtle import *
import math

def heart(t):
    return 15 * math.sin(t) ** 3, \
           12 * math.cos(t) - 5 * math.cos(2 * t) - 2 * math.cos(3 * t) - math.cos(4 * t)

speed(0)
bgcolor("black")
color("red")

for i in range(1000):
    x, y = heart(i * 0.01)
    goto(x * 20, y * 20)
    dot(5)

done()