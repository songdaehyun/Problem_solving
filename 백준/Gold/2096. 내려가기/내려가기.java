import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int[][][] dynamic = new int[2][5][2];
        for(int i = 1; i<N+1; i++){
            int one = sc.nextInt();
            dynamic[1][1][0] = Math.max(one + dynamic[0][1][0], one + dynamic[0][2][0]);
            dynamic[1][1][1] = Math.min(one + dynamic[0][1][1], one + dynamic[0][2][1]);

            int two = sc.nextInt();
            dynamic[1][2][0] = Math.max(two + dynamic[0][1][0], Math.max(two + dynamic[0][2][0], two + dynamic[0][3][0]));
            dynamic[1][2][1] = Math.min(two + dynamic[0][1][1], Math.min(two + dynamic[0][2][1], two + dynamic[0][3][1]));

            int three = sc.nextInt();
            dynamic[1][3][0] = Math.max(three + dynamic[0][2][0], three + dynamic[0][3][0]);
            dynamic[1][3][1] = Math.min(three + dynamic[0][2][1], three + dynamic[0][3][1]);

            for(int j = 1; j < 4; j++){
                dynamic[0][j][0] = dynamic[1][j][0];
                dynamic[0][j][1] = dynamic[1][j][1];
            }
        }

        //System.out.println(Arrays.deepToString(dynamic));
        int max = dynamic[1][1][0];
        int min = dynamic[1][1][1];
        for(int i = 2; i < 4; i++){
            if(dynamic[1][i][0] > max){
                max = dynamic[1][i][0];
            }
            if(dynamic[1][i][1] < min){
                min = dynamic[1][i][1];
            }
        }
        System.out.print(max + " ");
        System.out.println(min);
    }
}