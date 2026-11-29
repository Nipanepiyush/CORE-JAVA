/* print the numbers take the starting and ending number input */

import java.util.Scanner;

public class PrintNumbers {
   public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      System.out.println("|| PRINt THE NUMBERS ||");
      System.out.println("----------------------------");
      System.out.print("ENTER THE STARTING NUMBER: ");
      int start = sc.nextInt();
      System.out.print("ENTER THE ENDING NUMBER: ");
      int end = sc.nextInt();

      for (int i = start; i <= end; i++)
         System.out.print(i + " ");
   }
}