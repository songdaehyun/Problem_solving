class Solution {
    public int solution(int num1, int num2) {
        double temp = num1 / (double)num2;
        temp = temp*1000;
        int answer = (int)temp;
        return answer;
    }
}