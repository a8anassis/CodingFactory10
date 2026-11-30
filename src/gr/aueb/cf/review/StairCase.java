package gr.aueb.cf.review;

/**
 * Prints a right-aligned staircase of {@code #} characters to standard output.
 * <p>
 * For example, for {@code n = 4} the output is:
 * <pre>
 *    #
 *   ##
 *  ###
 * ####
 * </pre>
 */
public class StairCase {

    public static void main(String[] args) {
        printStair(20);
    }

    public static void printStair(int n) {
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n - i; j++) {
                System.out.print(" ");
            }
            for (int k = 1; k <= i; k++) {
                System.out.print("#");
            }
            System.out.println();
        }
    }
}
