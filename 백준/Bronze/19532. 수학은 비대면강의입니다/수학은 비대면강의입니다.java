import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        int d = sc.nextInt();
        int e = sc.nextInt();
        int f = sc.nextInt();

        for(int i = -999; i < 1000; i++){
            for(int j = -999; j < 1000; j++){
                if(equation(a,b,c,i,j) && equation(d,e,f,i,j)){
                    System.out.print(i + " " + j);
                }
            }
        }
        sc.close();
    }

    private static boolean equation(int a, int b, int c, int x, int y){
        if(a*x + b*y == c){
            return true;
        } else {
            return false;
        }
    }
}