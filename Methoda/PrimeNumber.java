/* Create a method isPrime(int num) that checks whether a number is prime. */

import java.util.Scanner;

public class PrimeNumber {

    public int checkPrime(int num) {

        if (num % 2 == 0) {
            System.out.println("NUMBER IS A PRIME NUMBER");
        } else {
            System.out.println("NUMBER IS NOT A PRIME NUMBER");
        }
        return num;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        PrimeNumber p1 = new PrimeNumber();

        System.out.println("|| CHECK NUMBER IS PRIME ||");
        System.out.print("ENTER THE NUMBER: ");
        int num = sc.nextInt();

        System.out.println("THE NUMBER IS PRIME NUMBER: " + p1.checkPrime(num));
    }
}
