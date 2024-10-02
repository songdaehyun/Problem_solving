class Solution {
    public int solution(int a, int b) {
        int answer = 0;
        int can1 = Integer.parseInt((a + "") + b);
        int can2 = Integer.parseInt((b + "") + a);
        if(can1 >= can2){
            answer = can1;
        }else{
            answer = can2;
        }
        return answer;
    }
}