import sys
N, M = map(int, input().split())
board = [line.strip() for line in sys.stdin.readlines()]

chess_board = [['W', 'B', 'W', 'B', 'W', 'B', 'W', 'B'],
               ['B', 'W', 'B', 'W', 'B', 'W', 'B', 'W'],
               ['W', 'B', 'W', 'B', 'W', 'B', 'W', 'B'],
               ['B', 'W', 'B', 'W', 'B', 'W', 'B', 'W'],
               ['W', 'B', 'W', 'B', 'W', 'B', 'W', 'B'],
               ['B', 'W', 'B', 'W', 'B', 'W', 'B', 'W'],
               ['W', 'B', 'W', 'B', 'W', 'B', 'W', 'B'],
               ['B', 'W', 'B', 'W', 'B', 'W', 'B', 'W']]

count_a = 0
count_b = 0
minimum = 65

for i in range((N-8)+1):
    for j in range((M-8)+1):
        # print(i, j)
        for x in range(i, i+8):
            for y in range(j, j+8):
                if board[x][y] != chess_board[x-i][y-j]:
                    count_a += 1
                else:
                    count_b += 1
        # print(count_a, count_b)
        this_min = min(count_a, count_b)
        if this_min < minimum:
            minimum = this_min
        count_a = count_b = 0

print(minimum)