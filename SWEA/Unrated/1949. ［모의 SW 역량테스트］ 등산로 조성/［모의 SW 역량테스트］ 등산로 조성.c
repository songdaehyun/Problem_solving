#include <stdio.h>

int delta[4][2] = { {1,0}, {-1,0}, {0,1}, {0,-1} };

typedef struct {
    int row;
    int col;
} Coord;

int find_max(int map[8][8], int size) {
    int result = 0;
    for (int i = 0; i < size;i++) {
        for (int j = 0;j < size;j++) {
            if (map[i][j] > result) {
                result = map[i][j];
            }
        }
    }
    return result;
}


int find_coords(int map[8][8], int size, int target, Coord coords[5]) {
    int count = 0;
    for (int i = 0; i < size;i++) {
        for (int j = 0;j < size;j++) {
            if (map[i][j] == target) {
                coords[count].row = i;
                coords[count].col = j;
                count++;
            }
        }
    }
    return count;
}

int find_max_road(int map[8][8], int visit[8][8], int size, int row, int col, int dig, int k) {
    visit[row][col] = 1;
    int max = 0;
    for (int i = 0;i < 4;i++) {
        int new_row = row + delta[i][0];
        int new_col = col + delta[i][1];
        if (new_row >= 0 && new_row < size && new_col >= 0 && new_col < size) {
            if (visit[new_row][new_col] == 0) {
                if (map[new_row][new_col] < map[row][col]) {
                    int tmp = find_max_road(map, visit, size, new_row, new_col, dig, k);
                    if (tmp > max) {
                        max = tmp;
                    }
                }
                else {
                    if (dig == 0) {
                        int diff = map[new_row][new_col] - map[row][col];
                        if (diff + 1 <= k) {
							int before = map[new_row][new_col];
                            map[new_row][new_col] = before - (diff + 1);
                            int tmp = find_max_road(map, visit, size, new_row, new_col, 1, k);
                            if (tmp > max) {
                                max = tmp;
                            }
							//땅파기 전으로 되돌리기
                            map[new_row][new_col] = before;
                        }
                    }
                }
            }
        }
    }
    visit[row][col] = 0;
    return 1 + max;
}

int main(void) {
    int tc;
    scanf("%d", &tc);
    for (int i = 0; i < tc; i++) {
        int n, k;
        int map[8][8];
        int visit[8][8] = { 0 };
        Coord coords[5];
        scanf("%d %d", &n, &k);
        for (int j = 0;j < n;j++) {
            for (int k = 0;k < n;k++) {
                scanf("%d", &map[j][k]);
            }
        }
        int target = find_max(map, n);
        //printf("%d\n", target);
        int count = find_coords(map, n, target, coords);
        //printf("%d\n", count);
        int result = 0;
        for (int p = 0; p < count;p++) {
            int tmp = find_max_road(map, visit, n, coords[p].row, coords[p].col, 0, k);
            if (tmp > result) {
                result = tmp;
            }
        }
        printf("#%d %d\n", i + 1, result);
    }
    return 0;
}