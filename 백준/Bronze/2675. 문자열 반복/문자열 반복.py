t = int(input())
for _ in range(t):
    r, string = input().split()
    r = int(r)
    result = ''
    for i in string:
        result += i*r
    print(result)