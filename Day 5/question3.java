public class question3 {
    public static void SaddleLookUp(int[][] grid) {
        int rows = grid.length;
        int cols = grid[0].length;

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                int current = grid[i][j];
                boolean isSaddlePoint = true;

                // 1. Must be strictly lowest in its row
                for (int k = 0; k < cols; k++) {
                    if (k != j && grid[i][k] <= current) {
                        isSaddlePoint = false;
                        break;
                    }
                }

                // 2. Must be strictly highest in its column
                if (isSaddlePoint) {
                    for (int k = 0; k < rows; k++) {
                        if (k != i && grid[k][j] >= current) {
                            isSaddlePoint = false;
                            break;
                        }
                    }
                }

                if (isSaddlePoint) {
                    System.out.println("Saddle Point: " + current + " at (Row " + (i + 1) + ", Col " + (j + 1) + ")");
                    return;
                }
            }
        }

        System.out.println("No Saddle Point found.");
    }

    public static void main(String[] args) {
        int[][] grid = {
            {3, 7, 8},
            {9, 11, 13},
            {18, 19, 19}
        };
        SaddleLookUp(grid);
    }
}