/* Write a method to calculate the sum of all elements in an array.  */

import java.util.Arrays;

public class SumofArray {

    public int sumofArray() {
        int sum = 0;

        int A[] = { 10, 20, 40, 50 };
        for (int i = 0; i < A.length; i++)

            sum = sum + A[i];
        return sum;
    }

    public static void main(String[] args) {

        SumofArray A1 = new SumofArray();
        System.out.println("SUM OF ARRAY IS: " + A1.sumofArray());

    }
}
