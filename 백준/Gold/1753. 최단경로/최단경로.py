import sys
input = sys.stdin.readline

V, E = map(int, input().split())

distance = [999999] * (V + 1)

visited = [False] * (V + 1)

start_nod = int(input())

adj_list = [[] for _ in range(V + 1)]


for j in range(E):
    u, v, w = map(int, input().split())
    adj_list[u].append((v, w))


def dj(start):

    visited[start] = True
    distance[start] = 0

    for i_0 in adj_list[start]:
        if i_0[1] < distance[i_0[0]]:
            distance[i_0[0]] = i_0[1]
        
    for _ in range(V - 1):
        min_distance = 999999
        for i_1 in range(1, V + 1):
            if distance[i_1] < min_distance and not visited[i_1]:
                min_distance = distance[i_1]
                min_index = i_1

        visited[min_index] = True

        for i_2 in adj_list[min_index]:
            distance[i_2[0]] = min(distance[i_2[0]], distance[min_index] + i_2[1])


dj(start_nod)


for k in range(1, V + 1):
    if k == start_nod:
        print(0)
    elif distance[k] == 999999:
        print('INF')
    else:
        print(distance[k])