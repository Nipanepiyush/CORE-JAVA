/* 1. Advanced Banking Management System Build a menu-driven banking application.

Requirements:

Check account balance.
Deposit and withdraw money.
Validate PIN before transactions.
Apply daily withdrawal limits.
Calculate transaction charges.
Display transaction summary.
Continue operations until the user exits. */

import java.util.Scanner;

public class BankApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char ch = ' ';
        do {

            System.out.println("\n\t\t!!! RBI BANK SYSTEM !!!");
            System.out.print("ENTER (START / STOP) TO OPERATE THE BANK SYSTEM: ");
            String Operation = sc.next();
            double Balance = 1050430.00;
            int Pin = 567425;

            if ("start".equalsIgnoreCase(Operation)) {
                System.out
                        .println("\n1. CHECK THE ACCOUNT BALANCE" + "\n2. DEPOSIT OR WITHDRAW MONEY"
                                + "\n3. TRANSFER MONEY"
                                + "\n4. CHECK TRANSFER HISTORY");
                System.out.print("\nENTER YOU CHOICE ACCORDING TO YOUR NEED: ");
                int choice = sc.nextInt();

                switch (choice) {
                    case 1:
                        System.out.print("ENTER PASSWORD TO CHECK BALANCE: ");
                        int Password = sc.nextInt();
                        if (Pin == Password) {
                            System.out.println("CORRECT PASSWORD");
                            System.out.println("\nREMAINING BALANCE IN ACCOUNT IS: " + Balance);
                            System.out.println("\n\t\t|| THANKYOU FOR VISITING ||");
                        } else {
                            System.out.println("\nINVALID PASSWORD");
                        }
                        break;

                    case 2:
                        System.out.print("\nENTER YOU PASSWORD TO DEPOSIT OR WITHDRAW: ");
                        int Password1 = sc.nextInt();
                        if (Pin != Password1) {
                            System.out.println("INVALID PASSWORD TRY AGAIN!");
                        } else {
                            System.out.println("CORRECT PASSWORD");

                            System.out.println("\n1. DEPOSITE" + "\n2. WITHDRAW");
                            System.out.print("\nENTER YOU CHOICE: ");
                            int choice2 = sc.nextInt();

                            switch (choice2) {
                                case 1:
                                    System.out.print("ENTER AMOUNT TO DEPOSIT: ");
                                    int Deposit = sc.nextInt();
                                    double Deposit_Balance = Balance + Deposit;
                                    System.out.println("TOTAL BALANCE IS: " + Deposit_Balance);
                                    System.out.println("\n\t\t|| THANKYOU FOR VISITING ||");
                                    break;

                                case 2:
                                    System.out.print("ENTER AMOUNT TO WITHDRAWAL: ");
                                    int Withdrawal = sc.nextInt();
                                    int Withdrawal_Limit = 20000;
                                    double Withdrawal_Balance = Balance - Withdrawal;

                                    if (Withdrawal <= Withdrawal_Limit) {
                                        System.out.println("TOTAL BALANCE IS: " + Withdrawal_Balance);
                                        System.out.println("\n\t\t|| THANKYOU FOR VISITING ||");
                                    } else
                                        System.out.println("\nTransaction failed: ₹" + Withdrawal
                                                + "exceeds your daily limit of ₹" + Withdrawal_Limit);
                                    break;

                                default: {
                                    System.out.println("INVALID OPTION TRY AGAIN!");
                                }
                            }
                        }
                        break;
                    case 3:
                        long Acc_No1 = 7559280605L, Acc_No2 = 8600159803L, Acc_no3 = 8767152122L;
                        int Transfer_Limit = 20000;

                        System.out.println("\n\t\t || TRANSFER MONEY ||");
                        System.out.print("\nENTER ACCOUNT NUMBER: ");
                        long Acc_Number = sc.nextLong();

                        if (Acc_Number == Acc_No1 || Acc_Number == Acc_No2 || Acc_Number == Acc_no3) {
                            System.out.print("ENTER AMOUNT TO TRANSFER: ");
                            int Transfer_Amount = sc.nextInt();
                            double Transfer_Charges = (0.25 / 100);

                            System.out.print("\nENTER PIN: ");
                            int Password2 = sc.nextInt();

                            if (Password2 == Pin) {
                                System.out.println("CORRECT PASSWORD");

                                if (Transfer_Amount > 0 && Transfer_Amount <= Transfer_Limit) {
                                    int Total_Balance = 0;
                                    if (Transfer_Amount >= 1000) {
                                        System.out.println(
                                                "TRANSFER CHARGES ARE: " + (Transfer_Amount * Transfer_Charges));
                                    } else {
                                        System.out.println("NO TRANSFER CHARES");
                                    }

                                    Balance = Balance - (Transfer_Amount + Total_Balance);
                                    System.out.println("MONEY TRANSFERED SUCCESSFULLY");
                                    System.out.println("\nTOTAL BALANCE IN ACCOUNT IS: " + Balance);
                                } else {
                                    System.out.println("\nTransaction failed: ₹" + Transfer_Amount
                                            + " exceeds your daily limit of ₹" + Transfer_Limit);
                                }
                            }

                            else {
                                System.out.println("INVALID PASSWORD");
                            }
                        } else {
                            System.out.println("\nINVALID ACCOUNT NUMBER");
                        }
                        break;

                    case 4:

                    default: {
                        System.out.println("INVALID OPERATION PEFORMED");
                    }
                }
            } else
                System.out.println("|| THANKYOU FOR VISITING ||");

            System.out.print("DID YOU WANT TO CONTINUE AGAIN! ENTER (Y / N): ");
            ch = sc.next().charAt(0);
        } while (ch == 'y' || ch == 'Y');
        System.out.println("\n\t\t|| THANKYOU FOR VISITING ||");
    }

}
