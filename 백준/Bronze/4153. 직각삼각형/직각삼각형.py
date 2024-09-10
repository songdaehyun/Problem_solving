while True:
    a, b, c = map(int, input().split())
    if a == 0:
        break
    else:
        if a*a == b*b + c*c:
            print("right")
        elif b*b == a*a + c*c:
            print("right")
        elif c*c == a*a + b*b:
            print("right")
        else:
            print("wrong")