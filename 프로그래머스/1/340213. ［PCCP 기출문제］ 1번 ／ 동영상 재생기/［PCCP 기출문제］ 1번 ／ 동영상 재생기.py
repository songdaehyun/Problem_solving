def solution(video_len, pos, op_start, op_end, commands):
    video_len_sec = timeToSecond(video_len)
    pos_sec = timeToSecond(pos)
    op_start_sec = timeToSecond(op_start)
    op_end_sec = timeToSecond(op_end)
    
    time = goOpen(pos_sec, op_start_sec, op_end_sec)
    for command in commands:
        if command == "prev":
            time = goPrev(time)
        else:
            time = goNext(time, video_len_sec)
            
        time = goOpen(time, op_start_sec, op_end_sec)
        
    minute = time // 60
    second = time % 60
    if minute < 10:
        minute = "0" + str(minute)
    else:
        minute = str(minute)
        
    if second < 10:
        second = "0" + str(second)
    else:
        second = str(second)
    answer = minute + ":" + second
    return answer



def timeToSecond(time):
    minute = int(time.split(':')[0])
    second = int(time.split(':')[1])
    
    result = minute*60 + second
    return result

def goOpen(pos, op_start, op_end):
    if(op_start <= pos <= op_end):
        return op_end
    else:
        return pos
    
def goNext(pos, video_len):
    return min(video_len, pos+10)

def goPrev(pos):
    return max(0, pos-10)
    