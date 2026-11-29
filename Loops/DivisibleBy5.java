/* Divisible By 5 */

import java.util.Scanner;

public class DivisibleBy5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("|| NUMBER DIVISIBLE BY 5 ||");
        System.out.println("--------------------------------");
        System.out.print("ENTER THE NUMBER: ");
        int n = sc.nextInt();

        System.out.print("THE NUMBERS IS DIVISIBLE BY 5 IS: ");
        for (int i = 0; i <= n; i++) {
            if (i % 5 == 0) {
                System.out.print(i + " ");
            }

        }

    }
}
