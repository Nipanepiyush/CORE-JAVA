/* Last Element of an Array */

public class LastElement {

    public void lastElement(int[] arr) {
        if (arr != null && arr.length > 0) {
            System.out.println("LAST ELEMENT OF ARRAY IS: " + arr[arr.length - 1]);
        } else {
            System.out.println("ARRAY IS EMPTY");
        }

    }

    public static void main(String[] args) {

        int arr[] = { 30, 50, 60 };
        LastElement le = new LastElement();

        le.lastElement(arr);

    }
}
