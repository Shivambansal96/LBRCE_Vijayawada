
public class Day3 {

    // ============================= QUESTION 1 =======================================
    public static void printNum(int n) {
        if (n == 0) {
            return;
        }

        System.out.println(n);
        printNum(n - 1);

    }
    // ============================= QUESTION 1 =======================================
    // ============================= QUESTION 2 =======================================

    public static void spiralMatrix(int[][] mat, int top, int bottom, int left, int right) {

        // if(top > bottom || left > right) {
        //     return;
        // }

        while (top < bottom && left < right) {

            for (int i = left; i <= right; i++) {
                System.out.print(mat[top][i] + " ");
            }

            for (int i = top + 1; i <= bottom; i++) { // i = 2, bottom = 2
                System.out.print(mat[i][right] + " "); // mat[2][2]
            }

            for (int i = right - 1; i >= left; i--) {  // i = 0, 1 >= 0
                System.out.print(mat[bottom][i] + " ");  // mat[2][0]
            }

            for (int i = bottom - 1; i > top; i--) {
                System.out.print(mat[i][left] + " ");
            }

            top++;
            bottom--;
            left++;
            right--;

        }
        // spiralMatrix(mat, top + 1, bottom - 1, left + 1, right - 1);

    }

    // ============================= QUESTION 2 =======================================
    public static void main(String[] args) {

        // int n = 5;
        // printNum(n);
        int[][] mat = {
            {1, 2, 3, 4}, // {(00, 01, 02, 03)}
            {12, 13, 14, 5}, // {(10, 11, 12, 13)}
            {11, 16, 15, 6}, // {(20, 21, 22, 23)}
            {10, 9, 8, 7} // {(30, 31, 32, 33)}
        };

        int n = mat.length - 1;
        int m = mat[0].length - 1;

        int left = 0;
        int right = n;
        int top = 0;
        int bottom = m;

        spiralMatrix(mat, top, bottom, left, right);

    }
}
