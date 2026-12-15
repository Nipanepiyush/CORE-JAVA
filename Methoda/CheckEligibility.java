/* Create a method checkEligibility(int age) that checks whether a person is eligible to vote. */

import java.util.Scanner;

class CheckEligibility {

    public int isEligible(int a) {
        if (a >= 18) {
            System.out.println("HE IS ELIGIBLE FOR VOTE");
        } else {
            System.out.println("HE IS NOT ELIGIBLE FOR VOTE");
        }
        return a;
    }

    public static void main(String[] args) {
        char ch = ' ';
        do {
            Scanner sc = new Scanner(System.in);

            CheckEligibility E1 = new CheckEligibility();

            System.out.println("|| VOTE ELIGIBILITY CALCULATOR ||");
            System.out.print("\nENTER YOUR AGE: ");
            int a = sc.nextInt();

            E1.isEligible(a);

            System.out.print("DO YOU WANT TO CONTINUE ENTER (Y / N): ");
            ch = sc.next().charAt(0);
        } while (ch == 'y' || ch == 'Y');
        System.out.println("\n|| THANKYOU ||");
    }
}
