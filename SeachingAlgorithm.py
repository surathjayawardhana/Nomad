while True:

    print("###########################################################################\n")
    print("1. Linear Search")
    print("2. Binary Search")
    q = int (input("Select Serching Algorithm (1/2):"))
    print("###########################################################################\n")

    if (q==1 or q==2):
        if q==1:
            print("Linear search")
        else:
            print("Binary search")
    else:
        print("'Invalid Input plz input correct index'")
        

    if (q==1):
        #Function Start
        def linear_search(array,target):
            hi = []
            for i in range(len(array)):
                if target == array[i]:
                    hi.append(i)
            return(hi)
        #Function End

        #INPUT Start
        a = list(map(int,input("Enter Array in (use a space for split Elements): ").split()))
        print("List = ",a,"\n")

        t = int(input("Enter Target: "))
        print("Target = ",t,"\n")
        #INPUT End

        #Display Content Start
        result = linear_search(a, t)

        if result:
            print(f"Target number ({t}) found at index: {result}\n")
        else:
            print("Target not found!\n")
        #Display Content End


        print("###########################################################################\n")

        k = input("Do you want to run again (y/n) : ").upper()
        if k == "Y":
            continue
        else:
            break

    if (q==2):

        #Function Start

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
        #Function End

        #INPUT Start
        a = list(map(int,input("Enter Array in (use a space for split Elements): ").split()))
        print("List = ",a,"\n")
        print("Sorted List = ",sorted(a),"\n")

        t = int(input("Enter Target: "))
        print("Target = ",t,"\n")
        #INPUT End

        #Display Content Start
        result = binary_search(a, t)

        if result != -1:
            print(f"Target number ({t}) found at index: {result}\n")
        else:
            print("Target not found!\n")
        #Display Content End          





        print("###########################################################################\n")

        k = input("Do you want to run again (y/n) : ").upper()
        if k == "Y":
            continue
        else:
            break