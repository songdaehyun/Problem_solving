import java.util.Arrays;

class Solution {
    public String solution(int[] numbers) {
        String[] conversion = new String[numbers.length];
        for(int i = 0; i<numbers.length; i++){
            conversion[i] = numbers[i] + "";
        }
        Arrays.sort(conversion, (a,b) ->{
            Integer ai = Integer.valueOf(a+b);
            Integer bi = Integer.valueOf(b+a);
            return bi-ai;
            });
        String answer = String.join("", conversion);
        if (answer.startsWith("0")) {
            return "0";
        }
        return answer;
    }
}