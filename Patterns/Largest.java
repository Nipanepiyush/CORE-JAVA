/* find teh largest number using mrthod */

import java.util.Scanner;

public class Largest {

    public static void largestNumber(int a, int b, int c) {

        if (a > b && b > c) {
            System.out.println("\nA IS GREATER NUMBER");
        } else if (a < b && b > c) {
            System.out.println("\nB IS GREATER NUMBER");
        } else if (a < b && b < c) {
            System.out.println("\nC IS GREATER NUMBER");
        } else
            System.out.println("\nBOTH ARE SAME");
    }

    public static void main(String[] args) {

        char ch = ' ';
        do {

            Scanner sc = new Scanner(System.in);

            System.out.println("|| CHECK THE LARGEST NUMBER ||");
            System.out.print("\nENTER NUMBER A: ");
            int a = sc.nextInt();
            System.out.print("ENTER NUMBER B: ");
            int b = sc.nextInt();
            System.out.print("ENTER NUMBER C: ");
            int c = sc.nextInt();
            largestNumber(a, b, c);

            System.out.print("DO YOU WNAT TO CHECK AGAIN ENTER (Y / N): ");
            ch = sc.next().charAt(0);
        } while (ch == 'Y' || ch == 'y');

        {
            System.out.println("|| THANKYOU ||");

        }

    }
}
