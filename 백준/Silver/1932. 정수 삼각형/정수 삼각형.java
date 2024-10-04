import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[][] tri = new int[n][n];
        for(int i=0; i<n;i++){
            for(int j=0; j<i+1;j++){
                tri[i][j] = sc.nextInt();
            }
        }
        for(int i=1; i<n; i++){
            for(int j=0; j<i+1; j++){
                if(j == 0){
                    tri[i][j] += tri[i-1][j];
                }else if(j == i){
                    tri[i][j] += tri[i-1][j-1];
                }else{
                    int can1 =tri[i-1][j-1];
                    int can2 = tri[i-1][j];
                    tri[i][j] += Math.max(can1, can2);
                }
            }
        }
        int answer = tri[n-1][0];
        for(int i=1; i<tri[n-1].length; i++){
            if(tri[n-1][i] > answer){
                answer = tri[n-1][i];
            }
        }
        System.out.println(answer);
    }
}