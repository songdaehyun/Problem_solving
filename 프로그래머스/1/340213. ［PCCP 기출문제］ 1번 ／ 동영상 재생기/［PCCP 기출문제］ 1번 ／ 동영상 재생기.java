class Solution {
    public String solution(String video_len, String pos, String op_start, String op_end, String[] commands) {
        String time = Video.skip(pos, op_start, op_end);
        System.out.println(time);
        for(int i=0; i< commands.length; i++){
            if(commands[i].equals("next")){
                time = Video.next(time, video_len);
            } else {
                time = Video.prev(time);
            }
            System.out.println(time);
            time = Video.skip(time, op_start, op_end);
            System.out.println(time);
        }
        String answer = time;
        return answer;
    }
}


class Video {
    static String prev(String time){
        int m = Convert.toM(time);
        int s = Convert.toS(time);
        if(s >= 10){
            s = s - 10;
        } else {
            if(m > 1){
                m = m - 1;
                s = 60 - (10 - s);
            } else {
                m = 0;
                s = 0;
            }
        }
        return Convert.toT(m, s);
    }
    
    static String next(String time, String endTime){
        int m = Convert.toM(time);
        int s = Convert.toS(time);
        int endM = Convert.toM(endTime);
        int endS = Convert.toS(endTime);
        if(s <= 49){
            s = s + 10;
        } else {
            s = (s + 10) - 60;
            m = m + 1;
        }
        if((m > endM) | ((m  == endM) & (s >= endS))){
            m = endM;
            s = endS;
        }
        return Convert.toT(m, s);
    }     

    static String skip(String time, String op_start, String op_end){
        int m = Convert.toM(time);
        int s = Convert.toS(time);
        int op_start_m = Convert.toM(op_start);
        int op_start_s = Convert.toS(op_start);
        int op_end_m = Convert.toM(op_end);
        int op_end_s = Convert.toS(op_end);
        
        if(((m > op_start_m) | ((m  == op_start_m) & (s >= op_start_s)))
           & ((m < op_end_m) | ((m  == op_end_m) & (s <= op_end_s)))){
            return op_end;
        } else {
            return time;
        }
    }
}


class Convert {
    static int toM(String time){
        String[] tmp = time.split(":");
        int result = Integer.parseInt(tmp[0]);
        return result;
    }
    
    static int toS(String time){
        String[] tmp = time.split(":");
        int result = Integer.parseInt(tmp[1]);
        return result;
    }
    
    static String toT(int m, int s){
        String minute, second;
        if(m < 10){
            minute = "0" + String.valueOf(m);
        } else {
            minute = String.valueOf(m);
        }
        
        if(s < 10){
            second = "0" + String.valueOf(s);
        } else {
            second = String.valueOf(s);
        }
        String result = minute +  ":" + second;
        return result;
    }
}