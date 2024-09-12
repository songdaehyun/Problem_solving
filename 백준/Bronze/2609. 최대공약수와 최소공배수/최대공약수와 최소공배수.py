##최대공약수와 최소공배수
N, M = map(int, input().split())
gcd = 0
lcm = 0
if N > M:
    dividend = N
    divisor = M
    while True:
        r = dividend % divisor
        if r == 0:
            gcd = divisor
            break
        else:
            dividend = divisor
            divisor = r
elif M > N:
    dividend = M
    divisor = N
    while True:
        r = dividend % divisor
        if r == 0:
            gcd = divisor
            break
        else:
            dividend = divisor
            divisor = r
else:
    gcd = M

lcm = (M//gcd)*N

print(gcd)
print(lcm)