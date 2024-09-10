import sys

# 전체 입력을 한 번에 읽고, 줄 단위로 나누기
input_data = sys.stdin.read().splitlines()

# 입력 데이터를 한 줄씩 처리
for line in input_data:
    a, b = map(int, line.split())
    if a == 0 and b == 0:
        break
    else:
        print(a+b)