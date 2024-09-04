import sys

# 빠른 입력을 위해 sys.stdin.read 사용
input = sys.stdin.read
data = input().split()

# N과 M을 입력받음
N = int(data[0])
M = int(data[1])

# 인접 리스트 초기화
adj_list = [[] for _ in range(N + 1)]

# 간선 정보 입력
index = 2
for _ in range(M):
    a = int(data[index])
    b = int(data[index + 1])
    adj_list[a].append(b)
    adj_list[b].append(a)
    index += 2

discoverd = [False for _ in range(N + 1)]
queue = []

def bfs(vertex):
    discoverd[vertex] = True
    queue.append(vertex)
    while queue:
        here = queue.pop(0)
        for i in adj_list[here]:
            if not discoverd[i]:
                discoverd[i] = True
                queue.append(i)

cc = 0
for i in range(1, N+1):
    if not discoverd[i]:
        cc += 1
        bfs(i)
    else:
        continue

print(cc)