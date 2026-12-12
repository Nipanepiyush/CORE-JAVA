/* Print the following pattern

12345
1234
123
12
1

Solution - Outer loop is for number of rows.  */

public class Pattern1 {
    public static void main(String[] args) {
        System.out.println("|| OUTER LOOP FOR NUMBERS ||");

        for (int i = 1; i <= 5; i++) {
            for (int j = i; j <= 5; j++) {
                System.out.print(j);
            }
            System.out.println(" ");
        }

    }
}
