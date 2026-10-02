from collections import deque

def canGo(cord, set, maps):
    if not (0 <= cord[0] < len(maps)):
        return False
    if not (0 <= cord[1] < len(maps[0])):
        return False
    if maps[cord[0]][cord[1]] == 0:
        return False
    if cord in set:
        return False
    return True

def directions(cord):
    result = [(cord[0]+1, cord[1]+0), (cord[0]+0, cord[1]+1), (cord[0]-1, cord[1]+0), (cord[0]+0, cord[1]-1)]
    return result

def solution(maps):
    row = len(maps)
    col = len(maps[0])
    inserted = set()
    que = deque()
    answer = -1
    
    que.append([(0,0), 1])
    inserted.add((0,0))
    
    while que:
        node = que.popleft()
        cord = node[0]
        distance = node[1]
        if cord == (row-1, col-1):
            answer = distance
            return answer
        else:
            for next_cord in directions(cord):
              if canGo(next_cord, inserted, maps) and next_cord not in inserted:
                que.append([next_cord, distance+1])
                inserted.add(next_cord)
    
    return answer