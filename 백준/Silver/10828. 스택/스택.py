N = int(input())
stack = []

def order(str):
    strings = str.split()
    a = strings[0]
    if len(strings) > 1:
        b = strings[1]
    if a == 'push':
        stack.append(int(b))
    elif a == 'pop':
        if stack:
            print(stack.pop())
        else:
            print(-1)
    elif a == 'size':
        print(len(stack))
    elif a == 'empty':
        if stack:
            print(0)
        else:
            print(1)
    else:
        if stack:
            print(stack[-1])
        else:
            print(-1)

for _ in range(N):
    order(input())