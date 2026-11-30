/* Print the squares of numbers from 1 to N. */

import java.util.Scanner;

public class SquareNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("|| PRINT THE SQUARE OF THE NUMBERS ||");
        System.out.println("-----------------------------------------");
        System.out.print("ENTER THE N NUMBER: ");
        int n = sc.nextInt();

        System.out.print("\nTHE SQUARE OF N NUMBER IS: ");
        for (int i = 0; i <= n; i++) {
            double sq = Math.pow(i, 2);
            System.out.print(sq + " ");
        }
        System.out.print("\nTHE CUBE OF N NUMBER IS: ");
        for (int i = 0; i <= n; i++) {
            double cb = Math.pow(i, 3);
            System.out.print(cb + " ");
        }
    }
}
