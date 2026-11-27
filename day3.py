red = [35,12,58,21,46,7]
num = red[0]

for i in red:
    if num > i:
        num = i
print(num)
input()

mal = []
while len(red) > 0:
    x = 0
    num = red[0]
    for i in range(len(red)):

        if num > red[i]:
                num = red[i]
                x=i
    red.pop(x)
    mal.append(num)

print(mal)

input()

dal = []
while len(mal) > 0:
    x = 0
    num = mal[0]
    for i in range(len(mal)):

        if num < mal[i]:
                num = mal[i]
                x=i
    mal.pop(x)
    dal.append(num)

print(dal)

input()

red = [35,12,58,21,46,7]
arr=[]
while len(red)>0:
    x = min(red)
    red.remove(x)
    arr.append(x)

print(arr)
input()

red = [35,12,58,21,46,7]
arr=[]
while len(red)>0:
    x = max(red)
    red.remove(x)
    arr.append(x)

print(arr)
input()

red = [35,12,58,21,46,7]
num = red[0]

for i in range(len(red)):
    if num > i:
    num = i