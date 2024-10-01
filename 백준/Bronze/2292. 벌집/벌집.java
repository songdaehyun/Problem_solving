import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int total = 1;
        int n = 0;
        while(true){
            if( N <= total){
                System.out.println(n+1);
                break;
            }else{
                n += 1;
                total += 6*n;
            }
        }
    }
}