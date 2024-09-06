T = int(input())
result = []
for _ in range(T):
    N = int(input())
    if N == 0:
        result.append((1,0))
        continue
    if N == 1:
        result.append((0,1))
        continue

    memo = [(1, 0), (0, 1)]
    for i in range(2, N + 1):
        tmp = (memo[i-1][0] + memo[i-2][0], memo[i-1][1] + memo[i-2][1])
        memo.append(tmp)

    result.append(memo[N])

for i in range(len(result)):
    print(result[i][0], result[i][1])