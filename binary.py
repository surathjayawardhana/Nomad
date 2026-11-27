def binary_search(array,target):
        array.sort()
        low = 0
        high = len(array)-1

        while high >= low:
            mid = (low + high)//2

            if target == array[mid]:
                return mid
            elif target > array[mid]:
                low = mid + 1
            else:
                high = mid -1

        return -1

print("*******************************************************")
a = list(map(int,input("Enter Array in (use a space for split Elements): ").split()))
print("List = ",a,"\n")
print("Sorted List = ",sorted(a),"\n")

t = int(input("Enter Target: "))
print("Target = ",t,"\n")

result = binary_search(a,t)
print("*******************************************************")
if result != -1:
    print(f"Target number ({t}) found at index: {result}\n")
else:
    print("Target not found!\n")
print("*******************************************************")
