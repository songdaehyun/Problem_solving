import java.util.HashSet;

class Solution {
    public boolean solution(String[] phone_book) {
        boolean answer = true;
        HashSet<String> set = new HashSet<>();
        for(String str: phone_book){
            set.add(str);
        }
        
        for(String str: phone_book){
            StringBuilder sb = new StringBuilder();
            for (int j = 0; j < str.length(); j++){
                sb.append(str.charAt(j));
                String here = sb.toString();
                if(set.contains(here) && !str.equals(here)){
                    answer = false;
                    return answer;
                }
            }
        }
        
        return answer;
    }
}