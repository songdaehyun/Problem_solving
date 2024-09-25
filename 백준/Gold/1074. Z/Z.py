N, r, c = map(int, input().split())
answer = 0
def Z(coordinate, N, r, c):
    if N == 0:
        return
    global answer
    w = 2**(N-2)
    if r < coordinate[0] and c < coordinate[1]:
        flag = 0
        coordinate[0] = coordinate[0] - w
        coordinate[1] = coordinate[1] - w
    elif r < coordinate[0] and c >= coordinate[1]:
        flag = 1
        coordinate[0] = coordinate[0] - w
        coordinate[1] = coordinate[1] + w
    elif r >= coordinate[0] and c < coordinate[1]:
        flag = 2
        coordinate[0] = coordinate[0] + w
        coordinate[1] = coordinate[1] - w
    else:
        flag = 3
        coordinate[0] = coordinate[0] + w
        coordinate[1] = coordinate[1] + w
    answer += flag * (4**(N-1))
    Z(coordinate, N-1, r, c)

Z([2**(N-1),2**(N-1)], N, r, c)
print(answer)