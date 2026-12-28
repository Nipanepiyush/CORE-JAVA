/* Write a method to calculate the sum of all elements in an array.  */

import java.util.Arrays;

public class SumofArray {

    public void sumofArray() {
        int sum = 0;

        int A[] = { 10, 20, 40, 50 };
        for (int i = 0; i < A.length; i++)

            sum = sum + A[i];
        System.out.print("SUM OF ARRAY IS: " + sum);

    }

    public static void main(String[] args) {

        SumofArray A1 = new SumofArray();
        A1.sumofArray();

    }
}
