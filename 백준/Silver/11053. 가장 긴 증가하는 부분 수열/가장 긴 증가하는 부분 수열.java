import java.util.HashMap;
import java.util.HashSet;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int[] arr = new int[N];
        HashSet<Integer> index = new HashSet<>();
        for(int i = 0; i< N; i++){
            arr[i] = sc.nextInt();
            index.add(i);
        }
        HashMap<Integer, HashSet<Integer>> map = new HashMap<>();
        for(int i = 0; i < N; i++){
            HashSet<Integer> set = new HashSet<>();
            for(int j=i+1; j<N; j++){
                if(arr[i] < arr[j]){
                    set.add(j);
                }
            }
            map.put(i, set);
        }

        int length = 0;
        while(!index.isEmpty()){
            //System.out.println(index);
            length += 1;
            HashSet<Integer> tmp = new HashSet<>();
            for(Integer element: index){
                tmp.addAll(map.get(element));
            }
            index = tmp;
        }
        System.out.println(length);
    }
}