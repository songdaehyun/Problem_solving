N = int(input())
size = list(map(int, input().split()))
T, P = map(int, input().split())

t = []
p = N % P
for i in size:
    q = i // T
    r = i % T
    if r == 0:
        t.append(q)
    else:
        t.append(q+1)
 
print(sum(t))
print(N // P, p)