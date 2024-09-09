N = int(input())
numbers = input()
partial_sum = 0
for i in numbers:
    partial_sum += int(i)
    
print(partial_sum)