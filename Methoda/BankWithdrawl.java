/* Create a method withdraw(int balance, int amount) that checks:

1. Whether the amount is positive.
2. Whether the balance is sufficient.
3. Whether the withdrawal is valid.  */

import java.util.Scanner;

public class BankWithdrawl {

    int balance = 10000;

    public void checkWithdraw(int balance, int amount) {
        if (amount <= 0) {
            System.out.println("PLEASE ENTER THE POSITIVE AMOUNT");
        } else if (amount > balance) {
            System.out.println("INSUFFICIENT BALANCE WITHDRAW SUCCESSFULLY");
        } else {
            balance = balance - amount;
            System.out.println("VALID WITHDRAWAL: SUCCESSFULLY WITHDRAWN " + amount);
            System.out.println("REMAINING BALANCE: " + balance);
        }
    }

    public int checkBalance(int pass) {
        if (pass == 5625) {
            System.out.println("REMAINING BALANCE: " + balance);
        } else {
            System.out.println("INVALID PASSWORD");
        }
        return pass;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        BankWithdrawl b1 = new BankWithdrawl();

        System.out.println("\n|| BANK WITHDRAW SYSTEM ||");

        System.out.println("\nSELECT OPERATIONS");
        System.out.println("1. WITHDRAW MONEY" + "\n2. CHECK BALANCE");
        System.out.println();
        System.out.print("ENTER YOUR CHOICE: ");
        int choice = sc.nextInt();
        switch (choice) {

            case 1: {
                System.out.print("\nENTER THE WITHDRAW AMOUNT: ");
                int amount = sc.nextInt();

                b1.checkWithdraw(b1.balance, amount);
                break;
            }

            case 2: {
                System.out.print("\nENTER YOUR PASSWORD: ");
                int pass = sc.nextInt();
                b1.checkBalance(pass);

                break;
            }
            default: {
                System.out.println("INVALID OPERATION");
            }
        }
    }
}
