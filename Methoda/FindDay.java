/*  Create a methodfindDay(int day) that accepts a number from 1–7 and returns the corresponding weekday. */

import java.util.Scanner;

public class FindDay {

    public int findDay(int Day) {
        if (Day == 1) {
            System.out.println("IT IS MONDAY");
        } else if (Day == 2) {
            System.out.println("IT IS TUESDAY");
        } else if (Day == 3) {
            System.out.println("IT IS WEDNESDAY");
        } else if (Day == 4) {
            System.out.println("IT IS THURSDAY");
        } else if (Day == 5) {
            System.out.println("IT IS FRIDAY");
        } else if (Day == 6) {
            System.out.println("IT IS SATURDAY");
        } else if (Day == 7) {
            System.out.println("IT IS SUNDAY");
        } else {
            System.out.println("INVALID DAY");
        }
        return Day;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("|| FIND THE WEEKDAY ||");
        System.out.print("\nENTER THE NUMBER: ");

        int Day = sc.nextInt();

        FindDay F1 = new FindDay();
        F1.findDay(Day);
    }
}
