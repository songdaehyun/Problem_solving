class Solution {
    public String solution(String my_string, String overwrite_string, int s) {
        String answer = "";
        for(int i = 0; i < my_string.length(); i++){
            if (i < s || i >= s + overwrite_string.length()){
                char c = my_string.charAt(i);
                answer += c;
            }else{
                answer += overwrite_string;
                i = s + overwrite_string.length()-1;
            }
        }
        return answer;
    }
}