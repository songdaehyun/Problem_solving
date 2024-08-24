N = int(input())
house_info = []

for _ in range(N):
    tmp = list(map(int, input().split()))
    house_info.append(tmp)

minimum_table = [[0,0,0] for _ in range(N)]

minimum_table[0][0], minimum_table[0][1], minimum_table[0][2] = house_info[0][0], house_info[0][1], house_info[0][2]

for i in range(1, N):
    minimum_table[i][0] = min(minimum_table[i-1][1], minimum_table[i-1][2]) + house_info[i][0]
    minimum_table[i][1] = min(minimum_table[i-1][0], minimum_table[i-1][2]) + house_info[i][1]
    minimum_table[i][2] = min(minimum_table[i-1][0], minimum_table[i-1][1]) + house_info[i][2]

print(min(minimum_table[N-1]))