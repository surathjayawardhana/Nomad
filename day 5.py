
#q01
def ls():
    array = [35,18,62,9,47,25]
    run = array[0]

    for i in range(len(array)):
        if run > array[i]:
            run = array[i]

    return(array.index(run))

print(ls())
input()

#q02
def remove():
    x = int(input("Enter the number you want to remove: "))
    numbers = [
    1, 2, 3, 4, 5, 6, 7, 8, 9, 10,
    11, 12, 13, 14, 15, 16, 17, 18, 19, 20,
    21, 22, 23, 24, 25, 26, 27, 28, 29, 30,
    31, 32, 33, 34, 35, 36, 37, 38, 39, 40,
    41, 42, 43, 44, 45, 46, 47, 48, 49, 50,
    51, 52, 53, 54, 55, 56, 57, 58, 59, 60,
    61, 62, 63, 64, 65, 66, 67, 68, 69, 70,
    71, 72, 73, 74, 75, 76, 77, 78, 79, 80,
    81, 82, 83, 84, 85, 86, 87, 88, 89, 90,
    91, 92, 93, 94, 95, 96, 97, 98, 99, 100
    ]

    for i in range (len(numbers)):
        if numbers[i] == x:
            numbers.pop(i)
            return(f"numbers.index({i}) = {numbers[i]-1} Has been Removed\n\n Updated List\n\n {numbers}")

    return("Number not Found")

print(remove())
input()

#q03

def bione(array,target):
    start = array[0]
    end = max(array)
    mid = (start + end)//2
    while True:
        if target > mid:
            start = mid+1
            mid = (start + end)//2
            if target == mid:
                return(print(f"Enterd value number {mid} index number = {array.index(mid)}"))
            else:
                continue
        else:
            end = mid-1
            mid = (start + end)//2
            if target == mid:
                return(print(f"Enterd value number {mid} index number = {array.index(mid)}"))
            else:
                continue
    return(-1)

print (bione([
    1, 2, 3, 4, 5, 6, 7, 8, 9, 10,
    11, 12, 13, 14, 15, 16, 17, 18, 19, 20,
    21, 22, 23, 24, 25, 26, 27, 28, 29, 30,
    31, 32, 33, 34, 35, 36, 37, 38, 39, 40,
    41, 42, 43, 44, 45, 46, 47, 48, 49, 50,
    51, 52, 53, 54, 55, 56, 57, 58, 59, 60,
    61, 62, 63, 64, 65, 66, 67, 68, 69, 70,
    71, 72, 73, 74, 75, 76, 77, 78, 79, 80,
    81, 82, 83, 84, 85, 86, 87, 88, 89, 90,
    91, 92, 93, 94, 95, 96, 97, 98, 99, 100
    ],69))

input()