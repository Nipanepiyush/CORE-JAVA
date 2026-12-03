/* Check whether a point lies in the first, second, third or fourth quadrant. */

import java.util.Scanner;

public class Quadrent {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("|| CHECK WEATHER THE POINT LIES ON 1st 2nd 3rd OR 4th QUADRENT ||");
        System.out.print("ENTER THE VALID ANGLE: ");
        int rawInput = sc.nextInt();

        if (rawInput >= 0 && rawInput <= 90)
            System.out.println("LIES ON FIRST QUADERNT \nALL ARE POSITIVE");
        if (rawInput >= 90 && rawInput <= 180)
            System.out.println("LIES ON SECOND QUADERNT \nSIN & COSEC ARE POSITIVE");
        if (rawInput >= 180 && rawInput <= 270)
            System.out.println("LIES ON THIRD QUADERNT \nTAN & COT ARE POSITIVE");
        if (rawInput >= 270 && rawInput <= 360)
            System.out.println("LIES ON FOURTH QUADRENT \nCOS & SEC ARE POSITIVE");
        else
            System.out.println("INVALID INPUT");
    }
}
