def hoursToMinute(time):
    hour = time // 100
    minute = time % 100
    result = hour * 60 + minute
    return result

def whenIsWeekend(startday):
    sunday = 6 - (startday -1)
    satureday = (sunday - 1) % 7 
    return (satureday, sunday)


def solution(schedules, timelogs, startday):
    employees = len(schedules)
    weekend = whenIsWeekend(startday)
    for i in range(employees):
        deadline = hoursToMinute(schedules[i]) + 10
        for j in range(7):
            if j in weekend:
                continue
            else:
                if hoursToMinute(timelogs[i][j]) > deadline:
                    employees = employees - 1
                    break
    answer = employees
    return answer