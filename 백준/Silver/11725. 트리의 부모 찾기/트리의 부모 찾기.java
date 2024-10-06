import java.io.*;
import java.util.ArrayList;
import java.util.StringTokenizer;

public class Main {
    static ArrayList<ArrayList<Integer>> adj_list = new ArrayList<>();
    static boolean[] visited;
    static int[] parent;

    public static void FindParent(int vertex){
        visited[vertex] = true;
        for(int j : adj_list.get(vertex)){
            if(!visited[j]){
                visited[j] = true;
                parent[j] = vertex;
                FindParent(j);
            }
        }
    }

    public static void main(String[] args)throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        int N = Integer.parseInt(br.readLine());
        for(int i =0; i<N+1; i++){
            adj_list.add(new ArrayList<>());
        }
        for(int i=0; i<N-1; i++){
            StringTokenizer st = new StringTokenizer(br.readLine());
            int v1 = Integer.parseInt(st.nextToken());
            int v2 = Integer.parseInt(st.nextToken());
            adj_list.get(v1).add(v2);
            adj_list.get(v2).add(v1);
        }
        visited = new boolean[N+1];
        parent = new int[N+1];
        FindParent(1);
        for(int i = 2; i < N+1; i++){
            bw.write(parent[i] + "\n");
        }

        bw.flush();
        bw.close();
    }
}