/* Print the pattern
 *       *
 *       *
 *       *
 * * * * *   */

public class U_Shape {
    public static void main(String[] args) {
        System.out.println("|| U SHAPE PATTERN ||");

        for (int i = 1; i <= 4; i++) {
            for (int j = 1; j <= 5; j++) {
                if (j == 1 || j == 4 || i == 4) {
                    System.out.print("* ");
                } else {
                    System.out.print("   ");
                }
            }
            System.out.println(" ");
        }
    }
}
