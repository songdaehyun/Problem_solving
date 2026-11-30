#include <stdio.h>
int cal(int n){
        int result = n - (2541-1998);
        return result;
}

int main(int argc, char *argv[]){
        int n;
        int result;
        scanf("%d", &n);
        result = cal(n);
        printf("%d\n", result);
        return 0;
}