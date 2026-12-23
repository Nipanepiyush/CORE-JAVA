/* FIND OUT THEMINIMUM NUMBER FROM THE ARRAY {10, 70, 20, 40} */

public class MinNumber {
    public static void main(String[] args) {
        System.out.println("|| FIND THE MINIMUM NUMBER FROM THE ARRAY ||");

        int A[] = { 50, 70, 20, 40, 10, 90 };
        int min = A[0];

        for (int i = 0; i < A.length - 1; i++) {
            if (min > A[i])
                min = A[i];
        }
        System.out.println("THE MAXIMUM NUMBER IN THE ARRAY IS: " + min);
    }
}