def doIt(index, sum, numbers, target):
    if index == len(numbers):
        if sum == target:
            return 1
        else:
            return 0
    else:
        plus_side = doIt(index+1, sum + numbers[index], numbers, target)
        minus_side = doIt(index+1, sum - numbers[index], numbers, target)
        return plus_side + minus_side

def solution(numbers, target):
    answer = doIt(0, 0, numbers, target)
    return answer