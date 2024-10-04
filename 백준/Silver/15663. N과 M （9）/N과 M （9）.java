import java.util.Arrays;
import java.util.HashSet;
import java.util.Scanner;

public class Main {

    static int N, M;
    static int[] nums;
    static int[] output;
    static boolean[] visited;
    static HashSet<String> set = new HashSet<>();

    public static void dfs(int depth) {
        if (depth == M ) {
            StringBuilder sb = new StringBuilder();
            for(int i=0; i<M; i++){
                sb.append(output[i]).append(" ");
            }
            if(!set.contains(sb.toString())){
                set.add(sb.toString());
                System.out.println(sb);
            }
            return;
        }
        for (int i = 0; i < N; i++) {
            if (!visited[i]) {
                visited[i] = true;
                output[depth] = nums[i];
                dfs(depth + 1);
                visited[i] = false;
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        N = sc.nextInt();
        M = sc.nextInt();
        nums = new int[N];
        output = new int[M];
        visited = new boolean[N];

        for (int i = 0; i < N; i++) {
            nums[i] = sc.nextInt();
        }

        Arrays.sort(nums);
        dfs(0);
    }
}