/* Create a method printNumbers(int n) that prints numbers from 1 to N. */

import java.util.Scanner;
class PrintNumber {

    public int printNumber(int num) {
        for (int i = 0; i <= num; i++) {
            System.out.println(i);
        }
        return num;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        PrintNumber n1 = new PrintNumber();

        System.out.println("|| PRINT NUMBERS ||");
        System.out.print("ENTER THE NUMBER: ");
        int num = sc.nextInt();

        System.out.print("PRINT THE NUMBERS: ");
        n1.printNumber(num);

    }
}
