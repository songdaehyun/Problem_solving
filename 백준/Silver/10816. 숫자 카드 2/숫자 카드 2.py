N = int(input())
number_list = list(map(int, input().split()))
numbers = dict()
for i in range(N):
    key = number_list[i]
    if key in numbers:
        numbers[key] += 1
    else:
        numbers[key] = 1
M = int(input())
number_list2 = list(map(int, input().split()))
result = [numbers.get(i, 0) for i in number_list2]
print(" ".join(map(str, result)))