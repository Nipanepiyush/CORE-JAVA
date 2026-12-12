/* Check Weather Number Is Positive Negative or Zero */

public class CheckNumber {

    public static void CheckNumber(int a) {

        if (a > 0)
            System.out.println("NUMBET IS POSITIVE");
        else if (a < 0)
            System.out.println("NUMBER IS NEGATIVE");
        else
            System.out.println("NUMBER IS ZERO");
    }

    public static void main(String[] args) {

        System.out.println("|| CHECK WEATHER NUMBER IS POSITIVE NEGATIVE OR ZERO ||");
        CheckNumber(-98);
    }
}
