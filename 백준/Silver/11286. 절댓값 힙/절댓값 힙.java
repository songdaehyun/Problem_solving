import java.util.PriorityQueue;
import java.util.Scanner;

public class Main {
    static public class Number implements Comparable<Number> {
        int signed;
        int unsigned;

        public Number(int integer){
            this.signed = integer;
            this.unsigned = Math.abs(integer);
        }

        @Override
        public int compareTo(Number o) {
            int absComparison = Integer.compare(this.unsigned, o.unsigned);
            if(absComparison != 0){
                return absComparison;
            }else{
                return Integer.compare(this.signed, o.signed);
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        PriorityQueue<Number> pq = new PriorityQueue<>();
        for(int i = 0; i < N; i++){
            int x = sc.nextInt();
            if(x != 0){
                pq.add(new Number(x));
            }else{
                if(pq.isEmpty()){
                    System.out.println(0);
                }else{
                    System.out.println(pq.poll().signed);
                }
            }
        }
    }
}