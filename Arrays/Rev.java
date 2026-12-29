
import java.util.Arrays;

public class rev {
    public static void main(String[] args) {
        int arr[] = { 10, 20, 40, 90 };

        for (int i = 0; i < arr.length / 2; i++) {
            int rev = arr[i];

            arr[i] = arr[arr.length - 1 - i];
            arr[arr.length - 1 - i] = rev;

        }
        System.out.println(Arrays.toString(arr));
    }
}
