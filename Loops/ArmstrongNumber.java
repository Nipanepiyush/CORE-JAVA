/* Write a program to check the Armstrong numbers.
If sum of cubes of each digit of the number is
equal to the number itself, then the number is called an
Armstrong number.

For example, 153 = ( 1 * 1 * 1 ) + ( 5 * 5* 5 ) + ( 3 * 3 * 3 )  */

import java.util.Scanner;

public class ArmstrongNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("|| CHECK WEATHER THE NUMBER IS AMSTRONG OR NOT ||");
        System.out.println("-------------------------------------------------------");
        System.out.println("ENTER THE NUMBER: ");
        int n = sc.nextInt();

        int num1 = n % 10;
        n = n / 10;

        int num2 = n % 10;
        n = n / 10;

        int num3 = n % 10;
        n = n / 10;

        double sum = Math.pow(num1, 3) + Math.pow(num2, 3) + Math.pow(num3, 3);
        System.out.println(sum);
    }
}
