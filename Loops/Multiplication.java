import java.util.*;

public class Multiplication {
       public static void main(String[] args) {
              Scanner scan = new Scanner(System.in);
              System.out.println("|| MULTIPLICATION TABLE ||");
              System.out.print("ENTER THE NUMBER:");
              int a = scan.nextInt();

              for (int i = 1; i <= 10; i++) {
                     System.out.println(a + " X " + i + " = " + a * i);
              }

       }
}