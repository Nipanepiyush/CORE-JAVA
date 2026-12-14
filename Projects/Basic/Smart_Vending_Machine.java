/* 2. Smart Vending Machine Develop a vending machine application.

Requirements:

Display multiple products with prices.
Allow product selection.
Check product availability.
Accept payment from customers.
Calculate remaining balance.
Update product stock.
Handle insufficient payment.
invalid negative amount
invalid 0 or negative product
retry payment method while loop */

import java.util.Scanner;

public class smart_vending_machine {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        char ch = ' ';
        do {
            System.out.println(" ");
            System.out.println("\t\t!!! SMART VENDING MACHINE !!!");
            System.out.print("ENTER THE (START / STOP) FOR OPERATING THE VENDING MACHINE: ");
            String opr = sc.next();

            if ("start".equalsIgnoreCase(opr)) {
                System.out.println();
                System.out.println("\t\t|| WELCOME TO PIYUSH VENDING ||");
                System.out.println("\t-----------------------------------------------");

                System.out.println("SELECT YOUR PRODUCT" +
                        "\n1. ORANGE JUICE" +
                        "\n2. COFFEE BOTTLE" +
                        "\n3. CHIPS PACKETS" +
                        "\n4. PROTEIN BAAR" +
                        "\n5. CUP NOODLES");
                System.out.println();
                System.out.print("SELECTED PRODUCT: ");
                int choice = sc.nextInt();

                switch (choice) {
                    case 1:
                        int prc1 = 100, stock1 = 100;
                        System.out.println("PRODUCT: ORANGE JUICE" + "\nPRICE: " + prc1 + " RS");
                        System.out.println();
                        System.out.print("SELECT YOUR ITEMS! HOW MUCH DO YOU WANT: ");
                        int crd1 = sc.nextInt();
                        if (stock1 < crd1) {
                            System.out.println("PRODUCT IS NOT AVAILABLE");
                            System.out.println();
                            System.out.println("\t\t|| THANKYOU FOR USING VENDING MACHINE ||");

                        } else {
                            System.out.println("YOUR TOTAL BILL IS: " + (crd1 * prc1) + " RS");
                            System.out.println();
                            System.out.print("ENTER YOUR AMOUNT: ");
                            int amt1 = sc.nextInt();
                            if (amt1 < (prc1 * crd1)) {
                                System.out.println();
                                System.out.println("INSUFFICIENT PAYMENT!");
                                System.out.println("RETRY PAYMET");
                                System.out.println();

                                if (amt1 <= 0) {
                                    System.out.println();
                                    System.out.println("INVALID PAYMENT IS NEGATIVE OR ZERO!");
                                    System.out.println("RETRY PAYMET");
                                    System.out.println();
                                }

                                while (amt1 < (crd1 * prc1)) {
                                    System.out.println("REMAINING PAYMENT IS: " + ((crd1 * prc1) - amt1 + "RS"));
                                    System.out.print("ENTER REMAINING PAYMENT: ");
                                    int rem1 = sc.nextInt();
                                    System.out.println("\n\t\t||  THANKYOU FOR PURCHASING||");

                                    while (rem1 <= 0) {
                                        System.out.print("INVALID PAYMENT ENTER A VALID AMOUNT: ");
                                        rem1 = sc.nextInt();
                                    }
                                    amt1 += rem1;
                                }

                            } else if (amt1 > (prc1 * crd1)) {
                                System.out.println();
                                System.out.println("SUCCESSFULLY WITHDRAW THE PRODUCT");
                                System.out.println("TACK YOUR BALANCE AMOUNT: " + (amt1 - (prc1 * crd1) + " RS"));
                                System.out.println();
                                System.out.println("TOTAL AVAILABE STOCK: " + (stock1 - crd1));
                                System.out.println();
                                System.out.println("\t\t|| THANKYOU FOR USING VENDING MACHINE SEE YOU SOON ||");
                            } else {
                                System.out.println();
                                System.out.println("SUCCESSFULLY WITHDRAW THE PRODUCT");
                                System.out.println();
                                System.out.println("TOTAL AVAILABE STOCK: " + (stock1 - crd1));
                                System.out.println();
                                System.out.println("\t\t|| THANKYOU FOR USING VENDING MACHINE SEE YOU SOON ||");
                            }
                        }
                        break;

                    case 2:
                        int prc2 = 150, stock2 = 0;
                        System.out.println("PRODUCT: COFFEE BOTTLE" + "\nPRICE: " + prc2 + " RS");
                        System.out.println();
                        System.out.print("SELECT YOUR ITEMS! HOW MUCH DO YOU WANT: ");
                        int crd2 = sc.nextInt();
                        if (stock2 < crd2) {
                            System.out.println("PRODUCT IS NOT AVAILABLE");
                            System.out.println();
                            System.out.println("\t\t|| THANKYOU FOR USING VENDING MACHINE ||");
                        } else {
                            System.out.print("ENTER YOUR AMOUNT: ");
                            int amt2 = sc.nextInt();
                            if (amt2 < (prc2 * crd2)) {
                                System.out.println();
                                System.out.println("INSUFFICIENT PAYMENT!");
                                System.out.println("TAKE BACK YOUR PAYMENT");
                                System.out.println();
                                System.out.println("\t\t|| THANKYOU FOR USING VENDING MACHINE ||");

                                if (amt2 <= 0) {
                                    System.out.println();
                                    System.out.println("INVALID PAYMENT IS NEGATIVE OR ZERO!");
                                    System.out.println("RETRY PAYMET");
                                    System.out.println();
                                }

                                while (amt2 < (crd2 * prc2)) {
                                    System.out.println("REMAINING PAYMENT IS: " + ((crd2 * prc2) - amt2 + "RS"));
                                    System.out.print("ENTER REMAINING PAYMENT: ");
                                    int rem2 = sc.nextInt();
                                    System.out.println("\n\t\t||  THANKYOU FOR PURCHASING||");

                                    while (rem2 <= 0) {
                                        System.out.print("INVALID PAYMENT ENTER A VALID AMOUNT: ");
                                        rem2 = sc.nextInt();
                                    }
                                    amt2 += rem2;
                                }

                            } else if (amt2 > (prc2 * crd2)) {
                                System.out.println();
                                System.out.println("SUCCESSFULLY WITHDRAW THE PRODUCT");
                                System.out.println("TACK YOUR BALANCE AMOUNT: " + (amt2 - (prc2 * crd2) + " RS"));
                                System.out.println();
                                System.out.println("TOTAL AVAILABE STOCK: " + (stock2 - crd2));
                                System.out.println();
                                System.out.println("\t\t|| THANKYOU FOR USING VENDING MACHINE SEE YOU SOON ||");
                            } else {
                                System.out.println();
                                System.out.println("SUCCESSFULLY WITHDRAW THE PRODUCT");
                                System.out.println();
                                System.out.println("TOTAL AVAILABE STOCK: " + (stock2 - crd2));
                                System.out.println();
                                System.out.println("\t\t|| THANKYOU FOR USING VENDING MACHINE SEE YOU SOON ||");
                            }
                        }
                        break;

                    case 3:
                        int prc3 = 50, stock3 = 10;
                        System.out.println("PRODUCT: CHIPS PACKET" + "\nPRICE: " + prc3 + " RS");
                        System.out.println();
                        System.out.print("SELECT YOUR ITEMS! HOW MUCH DO YOU WANT: ");
                        int crd3 = sc.nextInt();
                        if (stock3 < crd3) {
                            System.out.println("PRODUCT IS NOT AVAILABLE");
                            System.out.println();
                            System.out.println("\t\t|| THANKYOU FOR USING VENDING MACHINE ||");
                        } else {
                            System.out.print("ENTER YOUR AMOUNT: ");
                            int amt3 = sc.nextInt();
                            if (amt3 < (prc3 * crd3)) {
                                System.out.println();
                                System.out.println("INSUFFICIENT PAYMENT!");
                                System.out.println("TAKE BACK YOUR PAYMENT");
                                System.out.println();
                                System.out.println("\t\t|| THANKYOU FOR USING VENDING MACHINE ||");

                                if (amt3 <= 0) {
                                    System.out.println();
                                    System.out.println("INVALID PAYMENT IS NEGATIVE OR ZERO!");
                                    System.out.println("RETRY PAYMET");
                                    System.out.println();
                                }

                                while (amt3 < (crd3 * prc3)) {
                                    System.out.println("REMAINING PAYMENT IS: " + ((crd3 * prc3) - amt3 + "RS"));
                                    System.out.print("ENTER REMAINING PAYMENT: ");
                                    int rem3 = sc.nextInt();
                                    System.out.println("\n\t\t||  THANKYOU FOR PURCHASING||");

                                    while (rem3 <= 0) {
                                        System.out.print("INVALID PAYMENT ENTER A VALID AMOUNT: ");
                                        rem3 = sc.nextInt();
                                    }
                                    amt3 += rem3;
                                }

                            } else if (amt3 > (prc3 * crd3)) {
                                System.out.println();
                                System.out.println("SUCCESSFULLY WITHDRAW THE PRODUCT");
                                System.out.println("TACK YOUR BALANCE AMOUNT: " + (amt3 - (prc3 * crd3) + " RS"));
                                System.out.println();
                                System.out.println("TOTAL AVAILABE STOCK: " + (stock3 - crd3));
                                System.out.println();
                                System.out.println("\t\t|| THANKYOU FOR USING VENDING MACHINE SEE YOU SOON ||");
                            } else {
                                System.out.println();
                                System.out.println("SUCCESSFULLY WITHDRAW THE PRODUCT");
                                System.out.println();
                                System.out.println("TOTAL AVAILABE STOCK: " + (stock3 - crd3));
                                System.out.println();
                                System.out.println("\t\t|| THANKYOU FOR USING VENDING MACHINE SEE YOU SOON ||");
                            }
                        }
                        break;

                    case 4:
                        int prc4 = 70, stock4 = 50;
                        System.out.println("PRODUCT: PROTEIN BAAR" + "\nPRICE: " + prc4 + " RS");
                        System.out.println();
                        System.out.print("SELECT YOUR ITEMS! HOW MUCH DO YOU WANT: ");
                        int crd4 = sc.nextInt();
                        if (stock4 < crd4) {
                            System.out.println("PRODUCT IS NOT AVAILABLE");
                            System.out.println();
                            System.out.println("\t\t|| THANKYOU FOR USING VENDING MACHINE ||");
                        } else {
                            System.out.print("ENTER YOUR AMOUNT: ");
                            int amt4 = sc.nextInt();
                            if (amt4 < (prc4 * crd4)) {
                                System.out.println();
                                System.out.println("INSUFFICIENT PAYMENT!");
                                System.out.println("TAKE BACK YOUR PAYMENT");
                                System.out.println();
                                System.out.println("\t\t|| THANKYOU FOR USING VENDING MACHINE ||");

                                if (amt4 <= 0) {
                                    System.out.println();
                                    System.out.println("INVALID PAYMENT IS NEGATIVE OR ZERO!");
                                    System.out.println("RETRY PAYMET");
                                    System.out.println();
                                }

                                while (amt4 < (crd4 * prc4)) {
                                    System.out.println("REMAINING PAYMENT IS: " + ((crd4 * prc4) - amt4 + "RS"));
                                    System.out.print("ENTER REMAINING PAYMENT: ");
                                    int rem4 = sc.nextInt();
                                    System.out.println("\n\t\t||  THANKYOU FOR PURCHASING||");

                                    while (rem4 <= 0) {
                                        System.out.print("INVALID PAYMENT ENTER A VALID AMOUNT: ");
                                        rem4 = sc.nextInt();
                                    }
                                    amt4 += rem4;
                                }

                            } else if (amt4 > (prc4 * crd4)) {
                                System.out.println();
                                System.out.println("SUCCESSFULLY WITHDRAW THE PRODUCT");
                                System.out.println("TACK YOUR BALANCE AMOUNT: " + (amt4 - (prc4 * crd4) + " RS"));
                                System.out.println();
                                System.out.println("TOTAL AVAILABE STOCK: " + (stock4 - crd4));
                                System.out.println();
                                System.out.println("\t\t|| THANKYOU FOR USING VENDING MACHINE SEE YOU SOON ||");
                            } else {
                                System.out.println();
                                System.out.println("SUCCESSFULLY WITHDRAW THE PRODUCT");
                                System.out.println();
                                System.out.println("TOTAL AVAILABE STOCK: " + (stock4 - crd4));
                                System.out.println();
                                System.out.println("\t\t|| THANKYOU FOR USING VENDING MACHINE SEE YOU SOON ||");
                            }
                        }
                        break;

                    case 5:
                        int prc5 = 200, stock5 = 80;
                        System.out.println("PRODUCT: CUP NOODLES" + "\nPRICE: " + prc5 + " RS");
                        System.out.println();
                        System.out.print("SELECT YOUR ITEMS! HOW MUCH DO YOU WANT: ");
                        int crd5 = sc.nextInt();
                        if (stock5 < crd5) {
                            System.out.println("PRODUCT IS NOT AVAILABLE");
                            System.out.println();
                            System.out.println("\t\t|| THANKYOU FOR USING VENDING MACHINE ||");
                        } else {
                            System.out.print("ENTER YOUR AMOUNT: ");
                            int amt5 = sc.nextInt();
                            if (amt5 < (prc5 * crd5)) {
                                System.out.println();
                                System.out.println("INSUFFICIENT PAYMENT!");
                                System.out.println("TAKE BACK YOUR PAYMENT");
                                System.out.println();
                                System.out.println("\t\t|| THANKYOU FOR USING VENDING MACHINE ||");

                                if (amt5 <= 0) {
                                    System.out.println();
                                    System.out.println("INVALID PAYMENT IS NEGATIVE OR ZERO!");
                                    System.out.println("RETRY PAYMET");
                                    System.out.println();
                                }

                                while (amt5 < (crd5 * prc5)) {
                                    System.out.println("REMAINING PAYMENT IS: " + ((crd5 * prc5) - amt5 + "RS"));
                                    System.out.print("ENTER REMAINING PAYMENT: ");
                                    int rem5 = sc.nextInt();
                                    System.out.println("\n\t\t||  THANKYOU FOR PURCHASING||");

                                    while (rem5 <= 0) {
                                        System.out.print("INVALID PAYMENT ENTER A VALID AMOUNT: ");
                                        rem5 = sc.nextInt();
                                    }
                                    amt5 += rem5;
                                }

                            } else if (amt5 > (prc5 * crd5)) {
                                System.out.println();
                                System.out.println("SUCCESSFULLY WITHDRAW THE PRODUCT");
                                System.out.println("TACK YOUR BALANCE AMOUNT: " + (amt5 - (prc5 * crd5) + " RS"));
                                System.out.println();
                                System.out.println("TOTAL AVAILABE STOCK: " + (stock5 - crd5));
                                System.out.println();
                                System.out.println("\t\t|| THANKYOU FOR USING VENDING MACHINE SEE YOU SOON ||");
                            } else {
                                System.out.println();
                                System.out.println("SUCCESSFULLY WITHDRAW THE PRODUCT");
                                System.out.println();
                                System.out.println("TOTAL AVAILABE STOCK: " + (stock5 - crd5));
                                System.out.println();
                                System.out.println("\t\t|| THANKYOU FOR USING VENDING MACHINE SEE YOU SOON ||");
                            }
                        }
                        break;

                    default: {
                        System.out.println("INVALID CHOICE");
                        System.out.println();
                        System.out.println("ENTER THE PROPER PRODUCT");
                    }
                }

            } else {
                System.out.println("SEE YOU SOON HERE");
                System.out.println("|| THANKYOU ||");
            }
            System.out.print("\nDO YOU WANT TO CONTINUE PURCHASING (Y / N): ");
            String s1 = sc.next();
        }

        while (ch == 'Y' || ch == 'y');
        System.out.println("THANKYOU FOR VISITING");
    }
}
