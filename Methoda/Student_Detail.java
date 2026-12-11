/* Print Your Details

Create a method displayDetails() that prints your name, age, college name and branch.  */

public class Student_Detail {

    public static void displayDetails(String sname, int age, String college_name, String branch) {

        System.out.println("NAME: " + sname);
        System.out.println("AGE: " + age);
        System.out.println("COLLEGE NAME: " + college_name);
        System.out.println("BRANCH: " + branch);
    }

    public static void main(String[] args) {

        System.out.println("\n|| STUDENTS INFO ||");

        displayDetails("PIYUSH NIPANE", 20, "SURYODAYA COLLEGE", "COMPUTER ENGINEERING");
        System.out.println();
        displayDetails("AISHWARYA DHOLE", 23, "SURYODAYA COLLEGE", "COMPUTER ENGINEERING");
    }
}
