N = int(input())
original_coordinate = list(map(int, input().split()))
memo = dict()
sorted_coordinate = sorted(original_coordinate)
k = 0
before = sorted_coordinate[0]
memo[before] = k
for i in range(1, len(sorted_coordinate)):
    now = sorted_coordinate[i]
    if now != before:
        k += 1
        memo[now] = k
    before = now

answer = " ".join([str(memo[i]) for i in original_coordinate])
print(answer)