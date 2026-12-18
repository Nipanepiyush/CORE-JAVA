/* Create a method sumOfNumbers(int n) that returns the sum of numbers from 1 to N. */

import java.util.Scanner;

public class SumofNumber {
    int sum = 0;

    public int sumofNumber(int num) {

        for (int i = 1; i <= num; i++) {
            sum = sum + i;
        }
        return sum;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        SumofNumber s1 = new SumofNumber();

        System.out.println("|| FIND SUM OF N NUMBERS ||");
        System.out.print("\nENTER THE NUMBER: ");
        int num = sc.nextInt();

        int result = s1.sumofNumber(num);
        System.out.print("SUM OF N NUMBER IS: " + result);

    }
}
