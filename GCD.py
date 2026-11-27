def GCD(x,y):
    while y != 0:
        temp = x%y
        x=y
        y=temp
    return x

while True:
    n1 = int(input("\neNter num1 = "))
    n2 = int(input("eNter num2 = "))
    print(GCD(n1,n2))

    r = input("\ndo u wanna run again(y/n): ").upper
    if r == "N":
         break
    else:
        continue