#include <stdio.h>

int main(void){
    int t;
    scanf("%d", &t);

    for(int i=0; i<t; i++){
        int h, w, n;
        scanf("%d %d %d", &h, &w, &n);
        int q = n / h;
        int m = n % h;
        int line, floor;
        if(m == 0){
            line = q;
            floor = h;
        } else {
            line = q+1;
            floor = m;
        }
        if(line > 9){
            printf("%d%d\n", floor, line);
        } else{
            printf("%d0%d\n", floor, line);
        }
    }
    return 0;
}