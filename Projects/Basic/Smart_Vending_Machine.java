/* 2. Smart Vending Machine Develop a vending machine application.

Requirements:

Display multiple products with prices.
Allow product selection.
Check product availability.
Accept payment from customers.
Calculate remaining balance.
Update product stock.
Handle insufficient payment. */

import java.util.Scanner;

public class smart_vending_machine {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("\n!!! SMART VENDING MACHINE !!!");
        System.out.print("PLEASE ENTER (START / STOP) TO OPERATE THE MACHINE: ");
        String opr = sc.next();
        if (opr.equalsIgnoreCase("START")) {
            System.out.println("|| WELCOME TO PIYUSH VENDING ||");
            System.out.println("----------------------------------------------------------");

            System.out.println(
                    "\nSELECT YOUR PRODUCT:\n" +
                            "1. WATER BOTTLE\n" +
                            "2. CUP NOODLES\n" +
                            "3. COFFEE\n" +
                            "4. CHIPS\n" +
                            "5. DARK CHOCOLATE\n" +
                            "6. COOKIES\n" +
                            "7. PROTEIN BARS\n");

            System.out.print("SELECT PRODUCT: ");
            int choice = sc.nextInt();
            int wb = 100, cn = 0, cf = 50, dk = 100, ch = 50, c = 50, ck = 10, pb = 0;
            double price = 100.0;
            switch (choice) {
                case 1:
                    System.out.println("WATER BOTTLE");
                    if (wb >= 1)
                        System.out.println("\nAVAILABLE PRODUCT: " + wb + "\n" + "PRICE RS: " + price);
                    else
                        System.out.println("\nPRODUCT IS OUT OF STOCK \nTHANKYOU!");
                    break;

                case 2:
                    System.out.println("CUP NOODLES");
                    if (cn >= 1)
                        System.out.println("\nAVAILABLE PRODUCT: " + cn + "\n" + "PRICE RS: " + price);
                    else
                        System.out.println("\nPRODUCT IS OUT OF STOCK \nTHANKYOU!");
                    break;

                case 3:
                    System.out.println("COFFEE");
                    if (cf >= 1)
                        System.out.println("\nAVAILABLE PRODUCT: " + cf + "\n" + "PRICE RS: " + price);
                    else
                        System.out.println("\nPRODUCT IS OUT OF STOCK \nTHANKYOU!");
                    break;

                case 4:
                    System.out.println("Product: CHIPS");
                    if (ch >= 1)
                        System.out.println("\nAVAILABLE PRODUCT: " + ch + "\n" + "PRICE RS: " + price);
                    else
                        System.out.println("\nPRODUCT IS OUT OF STOCK \nTHANKYOU!");
                    break;

                case 5:
                    System.out.println("DARK CHOCOLATE");
                    if (dk >= 1)
                        System.out.println("\nAVAILABLE PRODUCT: " + dk + "\n" + "PRICE RS: " + price);
                    else
                        System.out.println("\nPRODUCT IS OUT OF STOCK \nTHANKYOU!");
                    break;

                case 6:
                    System.out.println("Product: COOKIES");
                    if (c >= 1)
                        System.out.println("\nAVAILABLE PRODUCT: " + c + "\n" + "PRICE RS: " + price);
                    else
                        System.out.println("\nPRODUCT IS OUT OF STOCK \nTHANKYOU!");
                    break;

                case 7:
                    System.out.println("PROTEIN BARS");
                    if (pb >= 1)
                        System.out.println("\nAVAILABLE PRODUCT: " + pb + "\n" + "PRICE RS: " + price);
                    else
                        System.out.println("\nPRODUCT IS OUT OF STOCK \nTHANKYOU!");
                    break;

                default:
                    System.out.println("INVALID CHOICE");

            }

            System.out.print("ENTER AMOUNT: ");
            int amt = sc.nextInt();
            if (price > 100 && price < 100)
                System.out.println("INVALID AMOUNT");
            else
                System.out.println("PRODUCT WITHDRAW SUCCESSFULLY");

        } else {
            System.out.println("|| THANKYOU ||");
        }
    }
}
