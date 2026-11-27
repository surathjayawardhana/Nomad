def Febonacci(x):
    if x < 1:
        return 0
    else:
        cfib = 1
        pfib =1

        for i in range(2,x):
            temp = cfib
            cfib = cfib + pfib
            pfib = temp
        return cfib

while True:
    m= int(input("eNter number = "))
    print(Febonacci(m))

    r = input("do u wanna run again(y/n): ").upper
    if r == "N":
         break
    else:
        continue