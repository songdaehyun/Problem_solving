import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

public class Main {
    static List<Integer> result = new ArrayList<>();

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st1 = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st1.nextToken());
        int k = Integer.parseInt(st1.nextToken());

        StringTokenizer st2 = new StringTokenizer(br.readLine());
        int[] A = new int[n];
        for (int i = 0; i < n; i++) {
            A[i] = Integer.parseInt(st2.nextToken());
        }
        merge_sort(A, 0, n-1);
        if(result.size() < k){
            System.out.println(-1);
        } else {
            System.out.println(result.get(k - 1));
        }
    }

    public static void merge_sort(int[] sequence, int start, int end){
        if(start < end){
            int mid = (start + end) / 2;
            merge_sort(sequence, start, mid);
            merge_sort(sequence, mid+1, end);
            merge(sequence, start, mid, end);
        }
    }

    public static void merge(int[] sequence, int start, int mid, int end){
        int[] tmp = new int[end - start + 1];
        int i = start;
        int j = mid+1;
        int t = 0;
        while(i <= mid && j <= end){
            if(sequence[i] < sequence[j]){
                tmp[t++] = sequence[i++];
            } else {
                tmp[t++] = sequence[j++];
            }
        }
        while(i <= mid){
            tmp[t++] = sequence[i++];
        }
        while(j <= end){
            tmp[t++] = sequence[j++];
        }
        i = start;
        t = 0;
        while(i <= end){
            sequence[i++] = tmp[t];
            result.add(tmp[t++]);
        }
    }
}