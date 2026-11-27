
def expression(exp):

    stack = []
    for char in exp:
        if char == "(":
            stack.append(char)

        elif char == ")":
            if len(stack) == 0:
                return "Not Balanced"
            stack.pop()

    if len(stack) == 0:
        return "Balanced"
    else:
        return "Not Balanced"
    

while True:
    x = input("Enter an expression : ")
    print(expression(x))
    print("_______________________________________________")