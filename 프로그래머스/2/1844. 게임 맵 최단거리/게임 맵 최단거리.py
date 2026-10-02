def solution(maps):
    
    row = len(maps)
    col = len(maps[0])
    
    def bfs():
        distance_matrix = [([-1] * col) for i in range(row)]
        queue = []
        delta = [[1,0], [0,1], [-1,0], [0,-1]]
        
        distance_matrix[0][0] = 0
        queue.append([0,0])
        
        while queue:
            point = queue.pop(0)
            for i in delta:
                x = point[0] + i[0]
                y = point[1] + i[1]
                
                if (x>= 0 and x < row) and (y>=0 and y < col):
                    if maps[x][y] == 1:
                        if distance_matrix[x][y] == -1:
                            distance_matrix[x][y] = distance_matrix[point[0]][point[1]] + 1
                            queue.append([x,y])
        
        if distance_matrix[row-1][col-1] == -1:
            return -1
        else:
            return distance_matrix[row-1][col-1] + 1
                            
    
                            
    answer = bfs()
    return answer