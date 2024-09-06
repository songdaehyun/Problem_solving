N = int(input())
time_list = list(map(int, input().split()))

time_list.sort()

total = 0
partial_sum = 0
for i in range(N):
    partial_sum = partial_sum + time_list[i]
    total += partial_sum

print(total)