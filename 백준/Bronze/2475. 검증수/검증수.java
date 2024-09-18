import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String input = sc.nextLine();  
        String[] parts = input.split(" ");
        int answer = 0;
        for (int i = 0; i < parts.length; i++) {
            int now = Integer.parseInt(parts[i]);
            answer += now*now;
        }
        answer = answer%10;
        System.out.println(answer);

	}

}