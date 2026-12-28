/* Write a method to find the length of an array. */


public class Length {

    public int calculateLength(int[] arr) {
        return arr.length;
    }

    public static void main(String[] args) {
        int arr[] = { 92, 89, 74, 56, 33 };

        Length len = new Length();

        int result = len.calculateLength(arr);
        System.out.println("LENGTH OF ARRAY IS: " + result);
    }
}
