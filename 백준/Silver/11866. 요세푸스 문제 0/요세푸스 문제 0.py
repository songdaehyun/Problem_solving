from collections import deque
N, K = map(int, input().split())
result = []
numbers = deque(range(1, N+1))
while numbers:
    for _ in range(K-1):
        numbers.append(numbers.popleft())
    result.append(numbers.popleft())

print('<'  + ", ".join(map(str, result)) + '>')