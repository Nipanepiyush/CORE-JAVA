/* Swap the number without using the third variable */

import java.util.Scanner;

public class Swap2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("|| SWAP THE NUMBER ||");
        System.out.print("\nENTER THE NUMBER A: ");
        int A = sc.nextInt();
        System.out.print("ENTER THE NUMBER B: ");
        int B = sc.nextInt();

        A = A + B;
        B = A - B;
        A = A - B;

        System.out.println("A AFTER SWAP IS: " + A);
        System.out.println("B AFTER SWAP IS: " + B);
    }
}
