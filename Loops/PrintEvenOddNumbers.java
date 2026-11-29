import java.util.Scanner;

public class PrintEvenOddNumbers {
        public static void main(String[] args) {

                Scanner scan = new Scanner(System.in);
                System.out.println("|| PRINT THE EVEN ODD NUMBERS ||");
                System.out.println("--------------------------------");
                System.out.print("Enter Value for N: ");
                int N = scan.nextInt();
                int sum1 = 0;
                int sum2 = 0;

                if (N <= 0) {
                        System.out.println("Invalid No Can't Print No: ");
                }

                System.out.print("\nEven NO: ");
                for (int i = 1; i <= N; i++) {
                        if (i % 2 == 0) {
                                sum1 = sum1 + i;
                                System.out.print(i + " ");
                        }
                }

                System.out.println("\nSUM OF EVEN NUMBER IS: " + sum1);

                System.out.print("\nOdd No:");
                for (int i = 1; i <= N; i++) {
                        if (i % 2 != 0) {
                                sum2 = sum2 + i;
                                System.out.print(i + " ");
                        }
                }
                System.out.println("\nSUM OF ODD NUMBER IS: " + sum2);

        }
}