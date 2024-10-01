import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int X = sc.nextInt();
        ArrayList arr = new ArrayList();
        for(int i = 0; i < N; i++){
            int a = sc.nextInt();
            if(a < X){
                arr.add(a);
            }
        }
        for(Object i: arr) {
            System.out.print(i + " ");
        }
    }
}