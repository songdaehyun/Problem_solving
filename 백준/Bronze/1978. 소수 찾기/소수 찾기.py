N = int(input())
numbers = list(map(int, input().split()))
#numbers = list(i for i in range(1, 1001))
p = 0
for i in range(N):
    next = numbers[i]
    if next == 1 or next == 0:
        continue
    half = int(next**0.5)
    flag = True
    for j in range(2, half + 1):
        if next % j == 0:
            flag = False
            break
    if flag:
        p += 1
print(p)