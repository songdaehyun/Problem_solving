import sys

# 입력 받기
N = int(sys.stdin.readline())  # 수의 개수 입력
numbers = [int(sys.stdin.readline()) for _ in range(N)]  # 수 N개 입력받기

# 정렬
numbers.sort()

# 출력
for num in numbers:
    print(num)
