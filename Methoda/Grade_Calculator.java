/* Create a method calculateGrade(int marks) that returns a grade based on marks. */

import java.util.Scanner;

public class Grade_Calculator {

    public static void calculateGrade(int m1, int m2, int m3, int m4, int m5) {

        int sum = m1 + m2 + m3 + m4 + m5;
        double pre = sum / 5.0;

        if (m1 < 0 || m1 > 100 && m2 < 0 || m2 > 100 && m3 < 0 || m3 > 100 && m4 < 0 || m4 > 100 && m5 < 0
                || m5 > 100) {
            System.out.print("PLEASE ENTER THE VALID MARKS");
        } else if (m1 < 35 || m2 < 35 || m3 < 35 || m4 < 35 || m5 < 35) {
            System.out.println("\nFAIL " + pre + "%");
        }

        else if (pre >= 90) {
            System.out.println("\nMERIT PASS " + pre + "%");
            System.out.println("GRADE A");
        } else if (pre <= 90 || pre >= 75) {
            System.out.println("\nFIRST CLASS DIVISION " + pre + "%");
            System.out.println("GRADE B");
        } else if (pre <= 75 || pre >= 55) {
            System.out.println("\nSECOND CLASS DIVISION " + pre + "%");
            System.out.println("GRADE C");
        } else if (pre <= 55 || pre >= 35) {
            System.out.println("\nPASS " + pre + "%");
            System.out.println("GRADE C");
        } else
            System.out.println("FAIL" + pre + "%");

    }

    public static void main(String[] args) {

        char ch = ' ';
        do {

            Scanner sc = new Scanner(System.in);
            System.out.println("\n|| CREATE THE METHOD FOR THE GRADE CALCULATOR ||");
            System.out.println("ENTER THE MARKS OBTAIN IN EACH SUBJECTS\n");

            System.out.print("ENTER THE MARKS OF ENGLISH: ");
            int m1 = sc.nextInt();

            System.out.print("ENTER THE MARKS OF HINDI: ");
            int m2 = sc.nextInt();

            System.out.print("ENTER THE MARKS OF MARATHI: ");
            int m3 = sc.nextInt();

            System.out.print("ENTER THE MARKS OF SCIENCE: ");
            int m4 = sc.nextInt();

            System.out.print("ENTER THE MARKS OF MATHS: ");
            int m5 = sc.nextInt();

            calculateGrade(m1, m2, m3, m4, m5);

            System.out.print("DO YOU WANT TO CONTINUE ENTER (Y / N): ");
            ch = sc.next().charAt(0);
        } while (ch == 'Y' || ch == 'y');
        System.out.println("\n|| THANKYOU ||");
    }
}
