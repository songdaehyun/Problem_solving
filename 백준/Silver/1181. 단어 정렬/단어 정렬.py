N = int(input())
collection = [[] for _ in range(50)]
for _ in range(N):
    word = input()
    collection[len(word)-1].append(word)

for i in collection:
    if len(i) > 0:
        distinct_set = set(i)
        distinct_list = list(distinct_set)
        distinct_list.sort()
        for j in distinct_list:
            print(j)