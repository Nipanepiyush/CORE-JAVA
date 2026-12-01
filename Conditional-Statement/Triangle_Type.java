/* if the three sides of a triangle are entered through the keyboard, write a program to check whether the triangle is
 isosceles, equilateral, scalene or right angled triangle. */

import java.util.Scanner;

class Triangle_Type {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("|| IDENTIFY THE TYPE OF TRIANGLE ||");
        System.out.println("---------------------------------------");

        System.out.print("ENTER THE SIDES OF THE TRIANGLE: ");
        int s1 = sc.nextInt(), s2 = sc.nextInt(), s3 = sc.nextInt();
        int sum = s1 + s2 + s3;
        if (sum == 90)
            System.out.println("THE TRINAGLE IS RIGHT ANGLE TRIANGLE " + sum);
        else if (s1 == s2 || s2 == s3)
            System.out.println("THE TRIANGLE IS ISOSCALES TRIANGLE " + sum);
        else if (s1 == s2 && s2 == s3)
            System.out.println("THE TRIANGLE IS EQUILATERAL TRIANGLE " + sum);
        else
            System.out.println("THE TRIANGLE IS SCALEN TRIANGLE " + sum);
    }
}