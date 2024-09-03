N = int(input())
score = []
for _ in range(N):
    score.append(int(input()))

memo = [[0, 0] for _ in range(N)]

memo[0][0] = score[0]
memo[0][1] = score[0]

if N > 1:
    memo[1][0] = score[0] + score[1]
    memo[1][1] = score[1]

    for i in range(2, N):
        memo[i][0] = memo[i-1][1] + score[i]
        memo[i][1] = max(memo[i-2][0], memo[i-2][1]) + score[i]

print(max(memo[N-1]))