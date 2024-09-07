N, M, V = map(int, input().split())
adj_list = [[] for _ in range(N+1)]
for _ in range(M):
    a, b = map(int, input().split())
    adj_list[a].append(b)
    adj_list[b].append(a)

for i in range(1, N+1):
    adj_list[i].sort()

dfs_order =[]
bfs_order = []

visited = [False for _ in range(N+1)]

def DFS(v):
    visited[v] = True
    dfs_order.append(v)
    for i in adj_list[v]:
        if not visited[i]:
            DFS(i)

discoverd = [False for _ in range(N+1)]
queue = []

def BFS(v):
    discoverd[v] = True
    queue.append(v)
    while queue:
        here = queue.pop(0)
        bfs_order.append(here)
        for i in adj_list[here]:
            if not discoverd[i]:
                discoverd[i] = True
                queue.append(i)

DFS(V)
BFS(V)

# 첫 번째 리스트 출력
print(' '.join(map(str, dfs_order)))

# 두 번째 리스트 출력
print(' '.join(map(str, bfs_order)))