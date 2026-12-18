/* Create a method factorial(int num) that calculates and returns the factorial. */

import java.util.Scanner;

public class Factorial {
    long fact = 1;

    public long checkFactorial(long num) {
        for (int i = 1; i <= num; i++) {
            fact = fact * i;
        }
        return fact;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Factorial f1 = new Factorial();

        System.out.println("|| FACTORIAL OF NUMBER ||");
        System.out.print("\nENTER THE NUMBER: ");
        int num = sc.nextInt();

        long result = f1.checkFactorial(num);
        System.out.println("FACTORIAL OF NUMBER IS: " + result);
    }
}
