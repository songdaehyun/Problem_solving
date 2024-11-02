import java.util.Arrays;
import java.util.PriorityQueue;
import java.util.Scanner;

public class Main {
    static class Node implements Comparable<Node> {
        int number;
        int weight;

        public Node(int a, int b){
            this.number = a;
            this.weight = b;
        }

        @Override
        public int compareTo(Node other) {
            return Integer.compare(this.weight, other.weight);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int K = sc.nextInt();

        int[] distance = new int[100001];
        Arrays.fill(distance, Integer.MAX_VALUE);
        distance[N] = 0;

        PriorityQueue<Node> pq = new PriorityQueue<>();
        pq.add(new Node(N, 0));

        while (!pq.isEmpty()){
            Node current = pq.poll();
            int number = current.number;
            int weight = current.weight;

            if(weight > distance[number]){
                continue;
            }
            if(0 <= number-1 && number-1 <= 100000){
                if(distance[number-1] > weight + 1){
                    distance[number-1] = weight + 1;
                    pq.add(new Node(number-1, weight+1));
                }
            }
            if(0 <= number+1 && number+1 <= 100000){
                if(distance[number+1] > weight + 1){
                    distance[number+1] = weight + 1;
                    pq.add(new Node(number+1, weight+1));
                }
            }
            if(0 <= number*2 && number*2 <= 100000){
                if(distance[number*2] > weight){
                    distance[number*2] = weight;
                    pq.add(new Node(number*2, weight));
                }
            }
        }
        System.out.println(distance[K]);
    }
}