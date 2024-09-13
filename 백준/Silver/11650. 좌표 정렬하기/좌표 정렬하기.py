import sys
input = sys.stdin.read().split()

n = int(input[0])
coordinates = list(zip(map(int, input[1::2]), map(int, input[2::2])))

coordinates.sort(key=lambda x: (x[0], x[1]))

for x, y in coordinates:
    print(x, y)