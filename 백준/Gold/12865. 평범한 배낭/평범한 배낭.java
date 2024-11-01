import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int K = sc.nextInt();
        int[][] products = new int[N+1][2];
        for(int i = 1; i < N+1; i++){
            int w = sc.nextInt();
            int v = sc.nextInt();
            products[i] = new int[]{w, v};
        }
        int[][][] dp = new int[K+1][N+1][2];
        for(int k = 1; k < K+1; k++){
            for(int n = 1; n < N+1; n++){
                int before_weight = dp[k][n-1][0];
                int before_value = dp[k][n-1][1];
                int product_weight = products[n][0];
                int product_value = products[n][1];
                dp[k][n][0] = before_weight;
                dp[k][n][1] = before_value;
                if(before_weight + product_weight <= k){
                    dp[k][n][0] = before_weight + product_weight;
                    dp[k][n][1] = before_value + product_value;
                }else{
                    if(product_weight <= k){
                        int candidate_weight = product_weight + dp[k-product_weight][n-1][0];
                        int candidate_value = product_value + dp[k-product_weight][n-1][1];
                        if(candidate_value > before_value){
                            dp[k][n][0] = candidate_weight;
                            dp[k][n][1] = candidate_value;
                        }else if(candidate_value == before_value && candidate_weight < before_weight){
                            dp[k][n][0] = candidate_weight;
                            dp[k][n][1] = candidate_value;
                        }
                    }
                }
            }
        }
        System.out.println(dp[K][N][1]);
    }
}