class Solution {
    public int solution(int n) {
        int answer = 0;
        if (n == 0){
            return answer;
        }else{
            for(int i = 1; i<=n; i++){
                int res = n % i;
                if(res == 0){
                    answer += i;
                }
            }
        }
        return answer;
    }
}