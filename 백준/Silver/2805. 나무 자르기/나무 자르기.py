N, M = map(int, input().split())
trees = list(map(int, input().split()))
start = 0
end = max(trees)
flag = 0
while start <= end:
    mid = (start + end)//2
    lumber = 0
    for i in trees:
        if i >= mid:
            lumber += i - mid

    if lumber == M:
        flag = 1
        break
    elif lumber > M:
        flag = 2
        start = mid + 1
    else:
        flag = 3
        end = mid - 1

if flag == 1 or flag == 2:
    print(mid)
else:
    print(mid-1)