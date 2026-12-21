#include <stdio.h>

int m,n;
int direct[2][2] = {{1,0},{0,1}};
int map[300][300];
int visited[300][300];

int dfs(int row, int col){
        visited[row][col] = 1;
        if(row == m-1 && col == n-1){
                return 1;
        } else {
                int sum = 0;
                for(int i=0;i<2;i++){
                        int new_row, new_col;
                        new_row = row + direct[i][0];
                        new_col = col + direct[i][1];
                        if(new_row > -1 && new_col > -1 && new_row < m && new_col < n && map[new_row][new_col] == 1 && visited[new_row][new_col] == 0){
                                sum = sum + dfs(new_row, new_col);
                        }
                }
                return sum;
        }
}



int main(void){
        scanf("%d %d",&n,&m);
        for(int i=0;i<m;i++){
                for(int j=0;j<n;j++){
                        scanf("%d", &map[i][j]);
                }
        }
        int result = dfs(0, 0);
        if(result == 1){
                printf("Yes\n");
        } else {
                printf("No\n");
        }
        return 0;
}