import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int answer = 0;
        int N = sc.nextInt();
        int K = sc.nextInt();
        int[] discoverd = new int[100001];
        Deque<Integer> que = new ArrayDeque<>();
        que.offerLast(N);
        while(!que.isEmpty()){
            int here = que.pollFirst();
            int[] arr = new int[]{here - 1, here + 1, 2*here};
            for(int i :arr){
                if(i >=0 && i <=100000){
                    if(discoverd[i] == 0){
                        discoverd[i] = discoverd[here] + 1;
                        que.offerLast(i);
                        if(i == K){
                            answer = discoverd[i];
                            break;
                        }
                    }
                }
            }
        }
        if(N == K){
            System.out.println(0);
        }else{
            System.out.println(answer);
        }
    }
}