## 2*n 타일을 채우는 방법은 2*(n-1) 방법 + 2*(n-2) 방법
## 피보나치임
n = int(input())
memo = [0 for _ in range(n+1)]

if n == 1:
    memo[1] = 1
    print(1)
elif n == 2:
    memo[2] = 2
    print(2)
else:
    memo[1] = 1
    memo[2] = 2
    for i in range(3, n+1):
        memo[i] = memo[i-1] + memo[i-2]
    answer = memo[n] % 10007
    print(answer)