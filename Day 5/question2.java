import java.util.Arrays;
public class question2 {
    public static void rotate90ClockWise(int [][] grid){
        int n = grid.length;

        for(int i = 0; i < n;i++){
            for(int j = i+1;j < n;j++){
                int temp = grid[i][j];
                grid[i][j] = grid[j][i];
                grid[j][i] = temp;
            }
        }

        for(int i = 0; i < n; i++){
            int left = 0;
            int right = n - 1;
            while(left < right){
                int temp = grid[i][left];
                grid[i][left] = grid[i][right];
                grid[i][right] = temp;
                left++;
                right--;

            }
        }
    }
    public static void main(String []args){
        int [] [] grid ={
            {1,2,3},
            {4,5,6},
            {7,8,9}
        };
       rotate90ClockWise(grid);
       System.out.println("Rotate 90 Clockwise");
       for(int i = 0; i < grid.length;i++){
        System.out.print(Arrays.toString(grid[i]));
       }
    }    
}
