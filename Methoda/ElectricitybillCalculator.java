import java.util.Scanner;

public class ElectricitybillCalculator {

    public void calculateBill(int unit) {
        if (unit <= 100) {
            System.out.println("ELECTRIC BILL IS: " + (unit * 2));
        } else if (unit > 100 && unit <= 200) {
            System.out.println("ELECTRIC BILL IS: " + ((100 * 2) + ((unit - 100) * 3)));
        } else {
            System.out.println("ELECTRIC BILL IS: " + ((100 * 2) + (100 * 3) + ((unit - 200) * 5)));
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ElectricitybillCalculator E1 = new ElectricitybillCalculator();

        System.out.println("|| ELECTRIC BILL CALCULATOR ||");
        System.out.print("\nENTER THE UNIT CONSUMPTION: ");
        int unit = sc.nextInt();

        E1.calculateBill(unit);
    }
}
