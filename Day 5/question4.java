

public public class question4{
    public static void printPascalTriangle(int rows) {
        int[][] triangle = new int[rows][rows];

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c <= r; c++) {
                // Outer edges: first and last element in every row is 1
                if (c == 0 || c == r) {
                    triangle[r][c] = 1;
                } else {
                    // Inner rule: sum of the two entries directly above
                    triangle[r][c] = triangle[r - 1][c - 1] + triangle[r - 1][c];
                }

                if (c > 0) {
                    System.out.print(" ");
                }
                System.out.print(triangle[r][c]);
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        int rows = 5;
        printPascalTriangle(rows);
    }
} {
    
}
