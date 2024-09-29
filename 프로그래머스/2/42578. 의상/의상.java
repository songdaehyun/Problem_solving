import java.util.HashMap;
class Solution {
    public int solution(String[][] clothes) {
        int answer = 1;
        HashMap<String, Integer> closet = new HashMap<>();
        for(String[] arr: clothes){
            String sort = arr[1];
            if(closet.containsKey(sort)){
                closet.put(sort, closet.get(sort) + 1);
            }else{
                closet.put(sort, 1);
            }
        }
        for(String key: closet.keySet()){
            answer = answer * (closet.get(key) + 1);
        }
        return answer - 1;
    }
}