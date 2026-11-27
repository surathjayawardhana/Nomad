stack=[]

def push():
    while True:
        x= input("Enter Element: ")
        stack.append(x)
        q = input("Do you want add another Element (y/n) : ")
        if q == 'n':
            break

def pop():
    while True:
        x= input("Do you want to pop() an elemnt (y/n):")
        print("*******************************************************")
        if x=="n":
            break
        else:
            stack.pop(-1)
            q = input("Do you want pop() another Element (y/n) : ")
            if q == 'n':
                break
print("*******************************************************")
print("*******************************************************")

print("Stack = " , stack)
print("*******************************************************")

push()
print("*******************************************************")
print("Stack = " , stack)
print("*******************************************************")

pop()
print("*******************************************************")
print("Stack = " , stack)
print("*******************************************************")

input()

Queue = []

def  enqueue():
    while True:
        x= input("Enter Element: ")
        Queue.append(x)
        q = input("Do you want Enqueue another Element (y/n) : ")
        if q == 'n':
            break

def dequeue():
    while True:
        x= input("Do you want to Dequeue() an elemnt (y/n):")
        print("*******************************************************")
        if x=="n":
            break
        else:
            Queue.pop(0)
            q = input("Do you want Dequeue() another Element (y/n) : ")
            if q == 'n':
                break  

print("*******************************************************")
print("*******************************************************")

print("Queue = " , Queue)
print("*******************************************************")

enqueue()
print("*******************************************************")
print("Queue = " , Queue)
print("*******************************************************")

dequeue()
print("*******************************************************")
print("Queue = " , Queue)
print("*******************************************************")

input()