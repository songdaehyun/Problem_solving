import sys
N = int(input())
my_set = 0

def order(str):
    global my_set
    strings = str.split()
    a = strings[0]
    if len(strings) > 1:
        b = int(strings[1])
    if a == 'add':
        my_set |=(1 << (b-1))
    elif a == 'remove':
        if my_set & (1 << (b-1)):
            my_set &= ~(1<<(b-1))
    elif a == 'check':
        if my_set&(1<<(b-1)):
            print(1)
        else:
            print(0)
    elif a == 'toggle':
        if my_set&(1<<(b-1)):
            my_set &= ~(1<<(b-1))
        else:
            my_set |=(1 << (b-1))
    elif a == 'all':
        my_set = (1<<20) -1
    else:
        my_set = 0


# orders = sys.stdin.readlines()
# for i in orders:
#     order(i.strip())

for _ in range(N):
    order(sys.stdin.readline().strip())