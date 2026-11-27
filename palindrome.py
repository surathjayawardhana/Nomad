def palindrome(word):
    stack = []

    for char in word:
        stack.append(char)
    reverse = "" 

    for i in range(len(stack)):
        reverse += stack.pop(-1)

    if word == reverse:
        print("___________________________________________\n")
        print(f"{word} is a palindrome ")
        print("___________________________________________\n")
    else:
        print("___________________________________________\n")
        print(f"{word} is a not a palindrome ")
        print("___________________________________________\n")

    return 1 


print(palindrome("LEVEL"))
print(palindrome("HELLO"))
print(palindrome("AMMA"))
print(palindrome("TENET"))
print(palindrome("ROTER"))
print(palindrome("MUM"))

input()