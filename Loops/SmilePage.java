/* Write a program to fill the entire screen with a smiling face.
The smiling face has an ASCII value 1. */

class SmilePage {
    public static void main(String[] args) {
        int count = 0;

        while (count < 3000) {
            System.out.print("😁");
            count++;
        }
    }
}
