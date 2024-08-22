def solution(num, total):
    m = sum(list(range(1,num)))
    n = (total - m)//num
    return list(range(n, n+num))