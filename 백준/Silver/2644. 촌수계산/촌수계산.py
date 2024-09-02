N = int(input())
start, end = map(int, input().split())
M = int(input())
adj_list = [[] for _ in range(N)]

for i in range(M):
    a, b = map(int, input().split())
    adj_list[a-1].append(b)
    adj_list[b-1].append(a)

visited = [-1 for _ in range(N)]

def dfs(vertex, chon):
    visited[vertex-1] = chon
    for i in adj_list[vertex-1]:
        if visited[i-1] == -1:
            dfs(i, chon + 1)

dfs(start, 0)
print(visited[end-1])