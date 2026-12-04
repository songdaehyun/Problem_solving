#include <stdio.h>
#include <string.h>

int check(char target,char *str){
        int match = 0;
        for(int i=0; i < strlen(str); i++){
                if(target == str[i]){
                        match = 1;
                        return i;
                }
        }
        if(match == 0){
                return -1;
        }
}



int main(void){
        char str[101];
        scanf("%s", str);
        for(char i=97; i<123;i++){
                printf("%d ", check(i, str));
        }
        printf("\n");
        return 0;
}