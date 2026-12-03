/* Any character is entered through the keyboard, write a
program to determine whether the character entered is a
capital letter, a small case letter, a digit or a special symbol.
The following table shows the range of ASCII values for
various characters.

Characters ASCII Values
A – Z  =  65 – 90
a – z  =  97 – 122
0 – 9  =  48 – 57
special symbols  =  0 - 47, 58 - 64, 91 - 96, 123 - 127  */

import java.util.Scanner;

public class ASCII2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("|| IDENTIFY WHEATHER THE ENTER VALUE IS SYMBOL UPPERCASE OR LOWERCASE ||");
        System.out.println("-------------------------------------------------------------------------------");

        System.out.print("ENTER ANY VALUE THROUGH KEYBOARD: ");
        char ch = sc.next().charAt(0);

        if (ch >= 65 && ch <= 95)
            System.out.println("ENTER VALUE IS UPPERCASE");
        else if (ch >= 97 && ch <= 122)
            System.out.println("ENTER VALUE IS LOWERCASE");
        else if (ch >= 48 && ch <= 57)
            System.out.println("ENTER VALUE IS UPPERCASE");
        else
            System.out.println("ENTER VALUE IS SPECIAL SYMBOL");
    }
}
