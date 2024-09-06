T = int(input())
result = []

for i in range(T):
    N = int(input())
    dynamic = [0, 1, 2, 4]
    if N == 1:
        result.append(1)
    elif N == 2:
        result.append(2)
    elif N == 3:
        result.append(4)
    else:
        for j in range(4, N + 1):
            a = dynamic[j-1]
            b = dynamic[j-2]
            c = dynamic[j-3]
            dynamic.append(a + b + c)

        result.append(dynamic[N])

for k in range(len(result)):
    print(result[k])