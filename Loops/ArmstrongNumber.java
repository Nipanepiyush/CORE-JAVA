/* Write a program to check the Armstrong numbers.
If sum of cubes of each digit of the number is
equal to the number itself, then the number is called an
Armstrong number.

For example, 153 = ( 1 * 1 * 1 ) + ( 5 * 5* 5 ) + ( 3 * 3 * 3 )  */

import java.util.Scanner;

class ArmstrongNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char ch = ' ';
        do{

        System.out.println("|| CHECK WHETHER THE NUMBER IS ARMSTRONG OR NOT ||");
        System.out.println("-------------------------------------------------------");
        System.out.print("ENTER THE NUMBER: ");

        int n = sc.nextInt();

        int sum = 0;

        while (n > 0) {

            int rem = n % 10;
            n = n / 10;

            sum = sum + (rem * rem * rem);
        }

        if (n == sum) {
            System.out.println("THE NUMBER IS AN ARMSTRONG NUMBER " + sum);
        } else {
            System.out.println("THE NUMBER IS NOT AN ARMSTRONG NUMBER " + sum);
        }
        System.out.println("DID YOU WANT TO CONTINUE (Y/N)");
        ch = sc.next().charAt(0);
    }
    while (ch== 'y' || ch == 'Y');
    System.out.println("BYY");
    }  
}