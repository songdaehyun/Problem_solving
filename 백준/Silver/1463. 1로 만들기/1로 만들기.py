N = int(input())
memo = dict()

memo[1] = 0
memo[2] = 1
memo[3] = 1


# def find_min(N):
#     candi = []
#     if N % 3 == 0:
#         candi.append(N//3)
#     if N % 2 == 0:
#         candi.append(N//2)
#     candi.append(N-1)

#     result = []
#     for i in candi:
#         if i in memo:
#             result.append(memo[i] + 1)
#         else:
#             memo[i] = find_min(i)
#             result.append(memo[i] + 1)

#     return min(result)

# print(find_min(N))


for i in range(1, N + 1):
    result = []
    if i in memo:
        pass
    else:
        if i % 3 == 0:
            result.append(memo[i//3] + 1)
        if i % 2 == 0:
            result.append(memo[i//2] + 1)
        result.append(memo[i-1] + 1)
    
        memo[i] = min(result)

print(memo[N])