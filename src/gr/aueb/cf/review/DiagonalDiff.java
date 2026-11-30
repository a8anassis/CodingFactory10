package gr.aueb.cf.review;

/**
 *
 */
public class DiagonalDiff {

    public static void main(String[] args) {
        int[][] arr = {
                {1, 14, 15},
                {2, 1, 8},
                {3, 3, 1}
        };

        System.out.println(diagonalDiff(arr));
    }

    /**
     * Υπολογίζει τη διαφορά των διαγωνίων ενός τετραγωνικού πίνακα.
     * Υποθέτει ότι ο πίνακας είναι τετραγωνικός.
     * @param arr   the square matrix.
     * @return the absolute difference between the sums of the matrix's diagonals.
     */
    public static int diagonalDiff(int[][] arr) {
        int diagonalA = 0;  // left to right
        int diagonalB = 0;  // right to left
        int diff = 0;

        for (int i = 0; i < arr.length; i++) {
            diagonalA += arr[i][i];
            diagonalB += arr[i][arr[i].length - 1 - i];
        }

        return Math.abs(diagonalA - diagonalB);
    }
}
