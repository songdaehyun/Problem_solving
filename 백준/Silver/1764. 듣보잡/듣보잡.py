N, M = map(int, input().split())

result = []
dont_hear = dict()
dont_see = dict()

for _ in range(N):
    dont_hear[input()] = 1

for _ in range(M):
    person = input()
    if dont_hear.get(person):
        result.append(person)

result.sort()
print(len(result))
for i in result:
    print(i)