import java.util.ArrayList;
import java.util.List;
import java.util.Collections;

class Solution {
    public int[] solution(int[] array, int[][] commands) {
        List<Integer> answer = new ArrayList<>();
        for (int a=0; a < commands.length; a++){
            int i = commands[a][0];
            int j = commands[a][1];
            int k = commands[a][2];
            List<Integer> sliced = new ArrayList<>();
            for(int b = i-1; b < j; b++){
                sliced.add(array[b]);
            }
            Collections.sort(sliced);
            answer.add(sliced.get(k-1));
        }
        return answer.stream().mapToInt(i -> i).toArray();
    }
}