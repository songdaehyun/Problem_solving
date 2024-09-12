N = int(input())
person_list = []
for i in range(N):
    a, b = input().split()
    person_list.append((int(a), b, i))

result = sorted(person_list, key=lambda x: (x[0], x[2]))
for i in result:
    print(i[0], i[1])