import sys
from collections import deque

N, M = map(int, input().split())

mape = sys.stdin.readlines()
mape = [list(map(int, i.strip().split())) for i in mape]
distance = [[-1 for _ in range(M)] for _ in range(N)]
target = (0, 0)

for i in range(N):
    for j in range(M):
        here = mape[i][j]
        if here == 2:
            target = (i, j)
            break

delta = [(1,0), (-1,0), (0,1), (0,-1)]
que = deque()

distance[target[0]][target[1]] = 0
que.append(target)
while que:
    here = que.popleft()
    for i in delta:
        next_x = here[0] + i[0]
        next_y = here[1] + i[1]
        if (next_x >= 0 and next_x < N) and (next_y >= 0 and next_y < M):
            if mape[next_x][next_y] == 1:
                if distance[next_x][next_y] == -1:
                    distance[next_x][next_y] = distance[here[0]][here[1]] + 1
                    que.append((next_x, next_y))
'''
2 0 0
0 0 0
0 0 0
'''
## 위와 같은 경우 갈수없는 땅은 갈 수 없기 때문에 거리를 0으로 모두 바꿔줘야함.
for i in range(N):
    for j in range(M):
        if mape[i][j] == 0:
            distance[i][j] = 0

for i in distance:
    print(' '.join(map(str, i)))