import java.util.Scanner;

public class Main {

    public static int max(int[] arr){
        int answer = arr[0];
        for(int i = 1; i<arr.length; i++){
            if(arr[i] > answer){
                answer = arr[i];
            }
        }
        return answer;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        for(int i = 0; i<t; i++){
            int n = sc.nextInt();
            int[][] stickers = new int[2][n];
            for(int j = 0; j<2; j++){
                for(int k=0; k<n; k++){
                    stickers[j][k] = sc.nextInt();
                }
            }
            //System.out.println(Arrays.deepToString(stickers));
            int[][] dynamic = new int[3][n];
            dynamic[0][0] = stickers[0][0];
            dynamic[1][0] = stickers[1][0];
            dynamic[2][0] = 0;

            for(int p = 1; p<n; p++){
                dynamic[0][p] = stickers[0][p] + Math.max(dynamic[1][p-1], dynamic[2][p-1]);
                dynamic[1][p] = stickers[1][p] + Math.max(dynamic[0][p-1], dynamic[2][p-1]);
                dynamic[2][p] = max(new int[]{dynamic[0][p-1], dynamic[1][p-1], dynamic[2][p-1]});
            }
            int answer = max(new int[]{dynamic[0][n-1], dynamic[1][n-1], dynamic[2][n-1]});
            System.out.println(answer);
        }

    }
}