N, M = map(int, input().split())
numbers = list(map(int, input().split()))
memo = dict()
memo[0] = 0
sum_to_N = 0
for i in range(1, N+1):
    sum_to_N += numbers[i-1]
    memo[i] = sum_to_N

result = []
for i in range(M):
    start, end = map(int, input().split())
    result.append(memo[end] - memo[start-1])

for i in range(M):
    print(result[i])