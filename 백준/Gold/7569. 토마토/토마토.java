import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int col = sc.nextInt();
        int row = sc.nextInt();
        int high = sc.nextInt();
        int zero = 0;
        Deque<int[]> que = new ArrayDeque<>();
        int[][] delta = {{1,0,0},{-1,0,0},{0,1,0},{0,-1,0},{0,0,1},{0,0,-1}};
        int[][][] box = new int[high][row][col];
        for(int z = 0; z< high; z++){
            for(int y = 0; y<row; y++){
                for(int x = 0; x<col; x++){
                    box[z][y][x] = sc.nextInt();
                    if (box[z][y][x] == 1){
                        que.offerLast(new int[]{z, y, x});
                    }
                    if(box[z][y][x] == 0){
                        zero +=1;
                    }
                }
            }
        }
        int[] here = new int[3];
        while(!que.isEmpty()){
            here = que.pollFirst();
            for(int[] cordi: delta){
                int new_z = cordi[0] + here[0];
                int new_y = cordi[1] + here[1];
                int new_x = cordi[2] + here[2];
                if(0 <= new_z && new_z <high && 0 <= new_y && new_y <row && 0 <= new_x && new_x < col){
                    if(box[new_z][new_y][new_x] == 0){
                        box[new_z][new_y][new_x] = box[here[0]][here[1]][here[2]] + 1;
                        zero -= 1;
                        que.offerLast(new int[]{new_z, new_y, new_x});    
                    }
                }
            }
        }
        
        if(zero != 0){
            System.out.println(-1);
        }else{
            System.out.println(box[here[0]][here[1]][here[2]] - 1);
        }
    }
}