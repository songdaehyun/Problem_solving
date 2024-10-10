import java.util.HashMap;
import java.util.Scanner;

public class Main {

    public long remain(HashMap<Long, Long> map, long A, long B, long C){
        if(map.containsKey(B)){
            return map.get(B);
        }
        if(B == 1){
            return A%C;
        }

        if(B%2 == 0){
            long answer = (remain(map, A, B/2, C) * remain(map,A, B/2, C)) % C;
            map.put(B, answer);
            return answer;
        }else{
            long answer = (remain(map, A, B-1, C) * (A % C)) % C;
            map.put(B, answer);
            return answer;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        HashMap<Long, Long> map = new HashMap<>();
        long A = sc.nextLong();
        long B = sc.nextLong();
        long C = sc.nextLong();

        Main sol = new Main();
        System.out.println(sol.remain(map, A, B, C));
    }
}