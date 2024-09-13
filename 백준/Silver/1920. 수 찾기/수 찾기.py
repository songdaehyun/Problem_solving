N = int(input())
numbers = set(map(int, input().split()))
M = int(input())
candidates = list(map(int, input().split()))

for i in candidates:
    if i in numbers:
        print(1)
    else:
        print(0)