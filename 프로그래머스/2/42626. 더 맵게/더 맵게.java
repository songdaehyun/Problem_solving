import java.util.*;
class Solution {
    public int solution(int[] scoville, int K) {
        int answer = 0;
        Queue<Integer> que = new PriorityQueue<>();
        for(int i : scoville){
            que.offer(i);
        }
        while(true){
            int smallest1 = que.poll();
            if (smallest1 >= K){
                break;
            }else{
                if(que.isEmpty()){
                    answer = -1;
                    break;
                }else{
                    int smallest2 = que.poll();
                    int new_food = smallest1 + (smallest2 * 2);
                    que.offer(new_food);
                    answer += 1;
                }
            }
        }
        return answer;
    }
}