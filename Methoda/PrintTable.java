/* Create a method printTable(int num) that prints the multiplication table of a given number. */

import java.util.Scanner;

public class PrintTable {

    public int printNumber(int num) {
        for (int i = 1; i <= 10; i++) {
            System.out.println(num + " X " + i + " = " + i * num);
        }
        return num;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        PrintTable t1 = new PrintTable();

        System.out.println("|| PRINT THE TABLE ||");
        System.out.print("\nENTER THE NUMBER: ");
        int num = sc.nextInt();

        t1.printNumber(num);
    }
}
