/* FIND THE MAXIMUM NUMBER FROM THE ARRAY {10, 50, 60, 80, 100} */

import java.util.Arrays;

public class MaxNumber {
    public static void main(String[] args) {
        int A[] = { 10, 50, 60, 80, 100 };
        int max = A[0];

        for (int i = 1; i < A.length; i++) {
            if (max < A[i])
                max = A[i];
        }

        System.out.println("|| FIND THE MAXIMUM NUMBER IN THE ARRAY ||");
        System.out.println("THE MAXIMUM NUMBER IN THE ARRAY IS: " + max);
    }

}
