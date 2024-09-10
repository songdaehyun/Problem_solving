index = 0
max = -1
for i in range(9):
    number = int(input())
    if number > max:
        max = number
        index = i
print(max)
print(index+1)