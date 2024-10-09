import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long A = sc.nextLong();
        long B = sc.nextLong();
        long answer = -2;
        Deque<long[]> que = new ArrayDeque<>();
        long[] first = {A, 0};
        que.offerLast(first);
        while(!que.isEmpty()){
            long[] here = que.pollFirst();
            if(here[0] == B){
                answer = here[1];
                break;
            }
            if(here[0]*2 <= B){
                long[] there1 = {here[0]*2, here[1] + 1};
                que.offerLast(there1);
            }

            if(here[0]*10 + 1 <= B){
                long[] there2 = {here[0]*10 + 1, here[1] + 1};
                que.offerLast(there2);
            }
        }
        System.out.println(answer+1);
    }
}