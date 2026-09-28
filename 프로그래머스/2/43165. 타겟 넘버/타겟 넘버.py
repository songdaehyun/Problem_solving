def recur(cur_index, cur_sum, numbers, target):
    if cur_index == len(numbers):
        if cur_sum == target:
            return 1
        else:
            return 0
    
    plus_sum = cur_sum
    plus_sum += numbers[cur_index]
    plus_side = recur(cur_index+1, plus_sum, numbers, target)
    
    minus_sum = cur_sum
    minus_sum -= numbers[cur_index]
    minus_side = recur(cur_index+1, minus_sum, numbers, target)
    
    return plus_side + minus_side

def solution(numbers, target):
    answer = recur(0, 0, numbers, target)
    return answer