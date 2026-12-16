/* Create a method checkTriangle(int a, int b, int c) that identifies whether a triangle is:

1. Equilateral
2. Isosceles
3. Scalene
4. Invalid triangle  */

import java.util.Scanner;

public class CheckTriangle {

    public void checkTriangle(int a, int b, int c) {

        if (a == b && b == c) {
            System.out.println("EQUILATERAL TRIANGLE");
        } else if (a == b || b == c || a == c) {
            System.out.println("ISOSCELES TRIANGLE");
        } else if (a != b && b != c) {
            System.out.println("SCALENE TRIANGLE");
        } else {
            System.out.println("INVALID TRIANGLE");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("|| CHECK TRIANGLE CLASSIFICATION ||");
        System.out.print("\nENTER THE SIDES OF THE TRIANGLE: ");

        CheckTriangle T1 = new CheckTriangle();

        int a = sc.nextInt(), b = sc.nextInt(), c = sc.nextInt();
        T1.checkTriangle(a, b, c);
    }
}
