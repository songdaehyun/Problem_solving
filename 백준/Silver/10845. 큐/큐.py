from collections import deque
import sys
N = int(input())
queue = deque()

def order(str):
    strings = str.split()
    a = strings[0]
    if len(strings) > 1:
        b = strings[1]
    if a == 'push':
        queue.append(int(b))
    elif a == 'pop':
        if queue:
            print(queue.popleft())
        else:
            print(-1)
    elif a == 'size':
        print(len(queue))
    elif a == 'empty':
        if queue:
            print(0)
        else:
            print(1)
    elif a == 'front':
        if queue:
            print(queue[0])
        else:
            print(-1)
    else:
        if queue:
            print(queue[-1])
        else:
            print(-1)        
        
orders = sys.stdin.readlines()
for i in orders:
    order(i.strip())