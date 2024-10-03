import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public void solution(int i , int N, int M, ArrayList<Integer> arr){
        arr.add(i);
        if(arr.size() == M){
            for(int k: arr){
                System.out.print(k + " ");
            }
            System.out.println();
            arr.remove(arr.size() - 1);
            return;
        }
        for(int j = i+1; j < N+1; j++){
            solution(j, N, M, arr);
        }
        arr.remove(arr.size() - 1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int M = sc.nextInt();
        Main sol = new Main();
        for(int i = 1; i < N+1; i++){
            ArrayList<Integer> arr = new ArrayList<>();
            sol.solution(i, N, M, arr);
        }
    }
}