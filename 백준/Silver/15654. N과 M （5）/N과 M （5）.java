import java.util.Arrays;
import java.util.HashSet;
import java.util.Scanner;

public class Main {
    public void solution(int index_len,int M, int depth, int[] result, int[] arr, HashSet<Integer> tracks){
        if(depth == M){
            for(int i = 0; i < M; i++){
                System.out.print(result[i] + " ");
            }
            System.out.println();
            return;
        }
        for(int i = 0; i < index_len; i++){
            if(!tracks.contains(i)){
                result[depth] = arr[i];
                tracks.add(i);
                solution(index_len, M, depth+1, result, arr, tracks);
                tracks.remove(i);
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int M = sc.nextInt();
        int[] arr = new int[N];
        int[] result = new int[M];
        for(int i = 0; i<N; i++) {
            arr[i] = sc.nextInt();
        }
        Main sol = new Main();
        HashSet<Integer> tracks = new HashSet<>();
        Arrays.sort(arr);
        sol.solution(N, M, 0, result, arr, tracks);

    }
}