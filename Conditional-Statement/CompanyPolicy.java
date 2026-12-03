/* The policy followed by a company to process customer orders
is given by the following rules:

(a) If a customer order is less than or equal to that in stock
and has credit is OK, supply has requirement.

(b) If has credit is not OK do not supply. Send him
intimation.

(c) If has credit is Ok but the item in stock is less than has
order, supply what is in stock. Intimate to him data the
balance will be shipped.  */

import java.util.Scanner;

public class CompanyPolicy {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println(" || CUSTOMER ORDER POLICY ||");
        System.out.println("---------------------------------");
        System.out.print("ENTER YOU CRADIT Y FOR OK / N FOR NOT OK: ");
        String cradit = sc.next();

        System.out.print("ENTER THE NUMBER OF ORDER: ");
        int odr = sc.nextInt();

        int stc = 10000;
        int bal = odr - stc;
        if (odr <= stc)
            System.out.println("CREDIT IS OK, ORDERED SUCCESSFULLY!");
        else if (odr > stc)
            System.out.println(
                    " FROM YOUR ORDER" + stc + "IS SUCCESSFULLY!\n" + bal + "BALANCE ORDER WILL SHIFT SOON!");
    }
}
