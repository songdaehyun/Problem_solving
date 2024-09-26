import sys
from collections import deque
M, N = map(int, input().split())
data = sys.stdin.readlines()
tomato = [list(map(int, i.strip().split())) for i in data]
que = deque()
zero = 0
answer = 0
delta = [(1,0), (-1,0), (0,1), (0,-1)]
for i in range(N):
    for j in range(M):
        if tomato[i][j] == 1:
            inf = {'cor': (i,j), 'day': 0}
            que.append(inf)
        elif tomato[i][j] == 0:
            zero += 1
        else:
            pass

while que:
    this = que.popleft()
    for i in delta:
        x = this['cor'][0] + i[0]
        y = this['cor'][1] + i[1]
        if 0<= x and x < N and 0 <= y and y < M:
            if tomato[x][y] == 0:
                tomato[x][y] = 1
                zero -= 1
                tmp = {'cor': (x,y), 'day':this['day'] + 1}
                que.append(tmp)

if zero == 0:
    answer = this['day']
else:
    answer = -1

print(answer)