N, M = map(int, input().split())
adj_list = [[] for _ in range(N + 1)]

for i in range(M):
    a, b = map(int, input().split())
    adj_list[a].append(b)
    adj_list[b].append(a)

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