/* Student Result Management

Create methods to:
1. Accept marks of five subjects.
2. Calculate total marks.
3. Calculate percentage.
4. Determine pass or fail.
5. Calculate the final grade.  */

import java.util.Scanner;

public class ResultManagement {

    public void getResult(int m1, int m2, int m3, int m4, int m5) {

        int sum = m1 + m2 + m3 + m4 + m5;
        double per = (sum / 500.0) * 100;

        if (m1 < 0 || m1 > 100 && m2 < 0 || m2 > 100 && m3 < 0 || m3 > 100 && m4 < 0 || m4 > 100
                || m5 < 0 && m5 > 100) {
            System.out.println("\nINVALID MARKS PLEASE ENTER VALID MARKS");
        } else if (m1 < 35 || m2 < 35 || m3 < 35 || m4 < 35 || m5 < 35) {
            System.out.println("TOTAL MARKS: " + sum);
            System.out.println("TOTAL PERCENTAGE: " + per);
            System.out.println("\nSTUDENT IS FAIL");
        } else if (per >= 85) {
            System.out.println("\nPASSED WITH FIRST DIVISION");
            System.out.println("TOTAL MARKS: " + sum);
            System.out.println("TOTAL PERCENTAGE: " + per);
            System.out.println("GRADE A");
        } else if (per > 75 || per <= 85) {
            System.out.println("\nPASSED WITH SECOND DIVISION");
            System.out.println("TOTAL MARKS: " + sum);
            System.out.println("TOTAL PERCENTAGE: " + per);
            System.out.println("GRADE B");
        } else if (per > 55 || per <= 75) {
            System.out.println("\nPASSED WITH THIRD DIVISION");
            System.out.println("TOTAL MARKS: " + sum);
            System.out.println("TOTAL PERCENTAGE: " + per);
            System.out.println("GRADE C");
        } else {
            System.out.println("\nPASS");
            System.out.println("TOTAL MARKS: " + sum);
            System.out.println("TOTAL PERCENTAGE: " + per);
            System.out.println("GRADE D");
        }
    }

    public static void main(String[] args) {

        char ch = ' ';
        do {

            Scanner sc = new Scanner(System.in);
            ResultManagement r1 = new ResultManagement();

            System.out.println("\n|| RESULT MANAGEMENT SYSTEM ||");
            System.out.println("\nENTER THE MARKS OBTAIN IN EACH SUBJECTS");
            System.out.print("ENTER ENGLISH MARKS: ");
            int sub1 = sc.nextInt();
            System.out.print("ENTER HINDI MARKS: ");
            int sub2 = sc.nextInt();
            System.out.print("ENTER MATHS MARKS: ");
            int sub3 = sc.nextInt();
            System.out.print("ENTER SCIENCE MARKS: ");
            int sub4 = sc.nextInt();
            System.out.print("ENTER SANSKRIT MARKS: ");
            int sub5 = sc.nextInt();

            r1.getResult(sub1, sub2, sub3, sub4, sub5);
            System.out.print("\nDO YOU WANT TO CONTINUE ENTER (Y / N): ");
            ch = sc.next().charAt(0);
        } while (ch == 'Y' || ch == 'y');
        System.out.println("\n|| THANKYOU ||");
    }
}