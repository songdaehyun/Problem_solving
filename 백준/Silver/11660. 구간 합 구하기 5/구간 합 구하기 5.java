import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int M = sc.nextInt();
        int[][] partialSum = new int[N+1][N+1];
        for(int i = 1; i< N+1; i++){
            for(int j = 1; j<N+1; j++){
                partialSum[i][j] = partialSum[i][j-1] + sc.nextInt();
            }
        }
        //System.out.println(Arrays.deepToString(partialSum));
        for(int i = 0; i< M; i++){
            int x1 = sc.nextInt();
            int y1 = sc.nextInt();
            int x2 = sc.nextInt();
            int y2 = sc.nextInt();
            int answer = 0;
            for(int j = x1; j < x2+1; j++){
                answer = answer + partialSum[j][y2] - partialSum[j][y1-1];
            }
            System.out.println(answer);
        }
    }
}