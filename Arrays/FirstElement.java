/* first element of array */

public class FirstElement {

    public void firstElement(int[] arr) {
        if (arr != null && arr.length > 0) {
            System.out.println("First element of array: " + arr[0]);
        } else {
            System.out.println("The array is empty.");
        }
    }

    public static void main(String[] args) {
        int[] arr = { 10, 90, 9, 50 };

        FirstElement fe = new FirstElement();
        fe.firstElement(arr);
    }
}
