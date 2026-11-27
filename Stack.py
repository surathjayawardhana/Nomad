# stack=[]
# if len(stack) < 6:
#     stack.append(15)
# if len(stack) < 6:
#     stack.append(25)
# if len(stack) < 6:
#     stack.append(35)
# if len(stack) > 0:
#     stack.pop(-1)
# if len(stack) < 6:
#     stack.append(45)
# if len(stack) < 6:
#     stack.append(55)
# if len(stack) < 6:
#     print(stack[-1])
# if len(stack) > 0:
#     stack.pop(-1)
# if len(stack) < 6:
#     stack.append(65)
# if len(stack) < 6:
#     print(stack,"\n")


stack1 = [12,25,38,41,56]
stack2 = [12,25,38,41,60]

for i in range(len(stack1)):
    rem = stack1.pop(-1)
    print(f"Remove = {rem}")
    print(stack1 , "\n")

print("************************************************\n")

for i in range(len(stack2)):
    rem = stack2.pop(-1)
    print(f"Remove = {rem}")
    print(stack2 , "\n")