def isYellow(signal, time):
    cycle = sum(signal)
    green = signal[0]
    yellow = signal[0] + signal[1]
    mod = time % cycle
    if mod <= 0:
        return False
    elif mod <= green:
        return False
    elif mod <= yellow:
        return True
    else:
        return False


def solution(signals):
    answer = -1
    count = 0
    iterate = 1
    for i in range(len(signals)):
        iterate = iterate * 20
    for i in range(2, iterate):
        for signal in signals:
            if isYellow(signal, i):
                count += 1
        if count == len(signals):
            answer = i
            break
        else:
            count = 0       
    return answer