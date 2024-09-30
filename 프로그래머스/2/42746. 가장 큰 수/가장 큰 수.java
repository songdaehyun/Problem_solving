import java.util.Arrays;

class Solution {
    public String solution(int[] numbers) {
        String[] conversion = new String[numbers.length];
        for(int i = 0; i<numbers.length; i++){
            conversion[i] = numbers[i] + "";
        }
        Arrays.sort(conversion, (a,b) ->{
            String order1 = a+b;
            String order2 = b+a;
            return order2.compareTo(order1);
            });
        String answer = String.join("", conversion);
        if (answer.startsWith("0")) {
            return "0";
        }
        return answer;
    }
}