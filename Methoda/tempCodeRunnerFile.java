/* Create a method calculateBill(int units) using these conditions:

- First 100 units: ₹2/unit
- Next 100 units: ₹3/unit
- Above 200 units: ₹5/unit.  */

import java.util.Scanner;

public class ElectricityBillCalculator {

    public void calculateBill(int unit) {
        if (unit <= 100) {
            System.out.println("CONSUMPTION PER UNIT IS 2RS");
            System.out.println("ELECTRIC BILL IS: " + (unit * 2));
        } else if (unit > 100 && unit <= 200) {
            System.out.println("CONSUMPTION PER UNIT IS 3RS");
            System.out.println("ELECTRIC BILL IS: " + (unit * 3));
        } else {
            System.out.println("CONSUMPTION PER UNIT IS 5RS");
            System.out.println("ELECTRIC BILL IS: " + (unit * 5));
        }
    }
}

public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

    ElectricityBillCalculator E1 = new ElectricityBillCalculator();

    System.out.println("|| ELECTRIC BILL CALCULATOR ||");
    System.out.print("\nENTER THE UNIT CONSUMPTION: ");
    int unit = sc.nextInt();

    E1.calculateBill(unit);
}
