import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int bag5 = 0;
        int bag3 = 0;
        bag5 = N / 5;
        int rest = N % 5;
        while(bag5 > -1){
            if (rest % 3 == 0){
                bag3 = rest / 3;
                System.out.println(bag5 + bag3);
                break;
            }else{
                if(bag5 == 0){
                    System.out.println(-1);
                    break;
                }else{
                    bag5 -= 1;
                    rest += 5;
                }
            }
        }

    }
}