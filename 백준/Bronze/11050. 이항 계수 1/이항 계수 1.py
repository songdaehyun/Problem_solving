n, m = map(int, input().split())

def factorial(N):
    if N == 0:
        return 1
    result = N
    for i in range(1, N):
        result = result*i
    return result

print(factorial(n)//((factorial(m)*factorial(n-m))))