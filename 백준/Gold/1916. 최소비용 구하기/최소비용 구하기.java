import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int M = sc.nextInt();
        HashMap<Integer, ArrayList<int[]>> adj_list = new HashMap<>();
        for(int i = 0; i<M; i++){
            int from = sc.nextInt();
            int to = sc.nextInt();
            int fee = sc.nextInt();
            if(adj_list.containsKey(from)){
                int[] tmp = {to, fee};
                adj_list.get(from).add(tmp);
            }else{
                int[] tmp = {to, fee};
                ArrayList<int[]> tmp2 = new ArrayList<>();
                tmp2.add(tmp);
                adj_list.put(from, tmp2);
            }
        }
        int source = sc.nextInt();
        int dest = sc.nextInt();
        long[] distance = new long[(int) (N+1)];
        Arrays.fill(distance, Long.MAX_VALUE);
        PriorityQueue<long[]> pq = new PriorityQueue<>((a, b) -> (a[1] < b[1]) ? -1 : ((a[1] > b[1]) ? 1 : 0));
        distance[source] = 0;
        pq.add(new long[]{source, distance[source]});
        HashSet<Integer> end = new HashSet<>();
        while(!pq.isEmpty()){
            long[] here = pq.poll();
            if(!end.contains((int) here[0])){
                end.add((int)here[0]);
                if(adj_list.containsKey((int) here[0])){
                    for(int[] neighbor : adj_list.get((int) here[0])){
                        if (distance[neighbor[0]] > here[1] + neighbor[1]){
                            distance[neighbor[0]] = here[1] + neighbor[1];
                            pq.offer(new long[]{neighbor[0], distance[neighbor[0]]});
                        }
                    }
                }
            }
        }
        System.out.println(distance[dest]);
    }
}