#include <stdio.h>
#include <stdlib.h>

typedef struct {
    int row;
    int col;
} Coord;

Coord homes[100];
Coord chikens[13];
int result = 1300;

int home_chicken_distance(Coord home, Coord chickens[13], int choices[], int size){
    int result = 100;
    for(int i=0; i<size; i++){
        int distance = abs(home.row - chickens[choices[i]].row) + abs(home.col - chickens[choices[i]].col);
        if(distance < result){
            result = distance;
        }
    }
    return result;
}

int city_chicken_distance(Coord homes[100], Coord chickens[13], int choices[], int size){
    int result = 0;
    for(int i=0; i<100; i++){
        if(homes[i].row != 0){
            result  = result + home_chicken_distance(homes[i], chickens, choices, size);
        }
    }
    return result;
}


void combination_print(int arr[],int size, int smallest_index, int candidate_num, int select_num){
    if(select_num==0){
        for(int i=0;i<size;i++){
            printf("%d ", arr[i]);
        }
        printf("\n");
    } else {
        for(int i=smallest_index;i<candidate_num;i++){
            arr[size - select_num] = i;
            combination_print(arr, size, i+1, candidate_num, select_num - 1); 
        }
    }
}

void combination_chicken(int arr[],int size, int smallest_index, int candidate_num, int select_num){
    if(select_num==0){
        int d = city_chicken_distance(homes, chikens, arr, size);
        if(d < result){
            result = d;
        }
    } else {
        for(int i=smallest_index;i<candidate_num;i++){
            arr[size - select_num] = i;
            combination_chicken(arr, size, i+1, candidate_num, select_num - 1); 
        }
    }
}


int main(void){
    int N, M;
    scanf("%d %d", &N, &M);
    int arr[M];

    int home = 0;
    int chick = 0;
    for(int r=1; r<N+1; r++){
        for(int c=1; c<N+1; c++){
            int tmp;
            scanf("%d", &tmp);
            if(tmp == 1){
                homes[home].row = r;
                homes[home].col = c;
                home++;
            } 
            if(tmp == 2){
                chikens[chick].row = r;
                chikens[chick].col = c;
                chick++;
            }
        }
    }
    /*
    for(int i=0; i<100; i++){
        printf("home %d, row %d, col %d\n", i, homes[i].row, homes[i].col);
    }
    for(int i=0; i<13; i++){
        printf("chick %d, row %d, col %d\n", i, chikens[i].row, chikens[i].col);
    }
    */
    combination_chicken(arr, M, 0, chick, M);
    printf("%d\n", result);
    return 0;
}