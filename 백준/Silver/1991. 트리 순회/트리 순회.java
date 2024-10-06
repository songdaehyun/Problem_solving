import java.util.HashMap;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        HashMap<String, String[]> map = new HashMap<>();
        for(int i = 0; i<N;i++){
            String key = sc.next();
            String[] value = new String[2];
            value[0] = sc.next();
            value[1] = sc.next();
            map.put(key, value);
        }
        Main sol = new Main();
        sol.pre(map, "A");
        System.out.println();

        sol.in(map, "A");
        System.out.println();

        sol.post(map, "A");
        System.out.println();
    }

    public void pre(HashMap<String, String[]> map, String node){
        System.out.print(node);
        String left = map.get(node)[0];
        String right = map.get(node)[1];
        if(!left.equals(".")){
            pre(map, left);
        }
        if(!right.equals(".")){
            pre(map, right);
        }
    }

    public void in(HashMap<String, String[]> map, String node){
        String left = map.get(node)[0];
        String right = map.get(node)[1];
        if(!left.equals(".")){
            in(map, left);
        }
        System.out.print(node);
        if(!right.equals(".")){
            in(map, right);
        }
    }

    public void post(HashMap<String, String[]> map, String node){
        String left = map.get(node)[0];
        String right = map.get(node)[1];
        if(!left.equals(".")){
            post(map, left);
        }
        if(!right.equals(".")){
            post(map, right);
        }
        System.out.print(node);
    }
}