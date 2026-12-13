/* Create a method isLeapYear(int year) that checks whether a given year is a leap year. */

import java.util.Scanner;

public class LeapYear {

    public static void LeapYear(int year) {

        if (year % 400 == 0 || (year % 100 != 0 && year % 4 == 0))
            System.out.println("IT IS A LEAP YEAR");
        else
            System.out.println("IT IS NOT A LEAP YEAR");
    }

    public static void main(String[] args) {

        char ch = ' ';
        do {
            Scanner sc = new Scanner(System.in);

            System.out.println("\n|| CHECK THE LEAP YEAR ||");
            System.out.print("\nENTER THE YEAR: ");
            int year = sc.nextInt();

            LeapYear(year);
            System.out.print("\nDO YOU WNAT TO CHECK AGAIN ENTER (Y / N): ");
            ch = sc.next().charAt(0);
        } while (ch == 'Y' || ch == 'y');
        System.out.println("|| THANKYOU ||");
    }
}
