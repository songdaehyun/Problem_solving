import sys
N = int(input())
data = sys.stdin.readlines()
rectangle = [list(map(int, i.strip().split())) for i in data]

blue = 0
white = 0
def do_it(int1, int2):
    global blue, white
    if int1[0] == int1[1]:
        if rectangle[int1[0]][int2[0]] == 0:
            white += 1
        else:
            blue += 1
        return
    count = 0
    for i in range(int1[0], int1[1]+1):
        for j in range(int2[0], int2[1]+1):
            count += rectangle[i][j]
    if count == 0:
        white += 1
        return
    if count == (int1[1]-int1[0]+1)*(int1[1]-int1[0]+1):
        blue += 1
        return

    mid1 = (int1[0] + int1[1])//2
    mid2 = (int2[0] + int2[1])//2

    do_it((int1[0], mid1), (int2[0], mid2))
    do_it((int1[0], mid1), (mid2+1, int2[1]))
    do_it((mid1+1, int1[1]), (int2[0], mid2))
    do_it((mid1+1, int1[1]), (mid2+1, int2[1]))

do_it((0, N-1), (0, N-1))
print(white)
print(blue)