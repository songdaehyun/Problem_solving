import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int K = sc.nextInt();
        int[] product_w = new int[N+1];
        int[] product_v = new int[N+1];
        for(int i = 1; i < N+1; i++){
            int w = sc.nextInt();
            int v = sc.nextInt();
            product_w[i] = w;
            product_v[i] = v;
        }
        int[][] dp = new int[K+1][N+1];
        for(int k = 1; k<K+1; k++){
            for(int n=1; n<N+1; n++){
                if(product_w[n] <= k){
                    dp[k][n] = Math.max(product_v[n] + dp[k-product_w[n]][n-1], dp[k][n-1]);
                }else{
                    dp[k][n] = dp[k][n-1];
                }
            }
        }
        System.out.println(dp[K][N]);
    }
}