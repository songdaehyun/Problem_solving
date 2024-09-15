import sys
T = int(input())
for _ in range(T):
    string = list(sys.stdin.readline().strip())
    stack = []
    for i in string:
        if i == '(':
            stack.append(i)
        else:
            if stack and stack[-1] == '(':
                stack.pop()
            else:
                stack.append(i)
    if stack:
        print("NO")
    else:
        print("YES")