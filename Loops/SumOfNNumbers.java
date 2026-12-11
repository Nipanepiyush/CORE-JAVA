/* PRINT THE SUM OF N NUMBERS */

import java.util.Scanner;

public class SumOfNNumbers {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("|| SUM OF N NATURAL NUMBERS ||");
        System.out.print("ENTER VALID NUMBER: ");
        int N = sc.nextInt();
        int sum = 0;

        for (int i = 1; i <= N; i++) {
            sum = sum + i;

        }
        System.out.println("SUM OF NUMBER IS: " + sum);
    }
}