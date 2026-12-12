/* Check Number is Even or Odd Using Methods */

public class EvenOdd {

    public static void CheckEvenOdd(int a) {
        if (a % 2 == 0)
            System.out.println("IT IS EVEN NUMBER");
        else
            System.out.println("IT IS ODD NUMBER");
    }

    public static void main(String[] args) {
        System.out.println("|| CHECK EVEN OR ODD NUMBER ||");
        CheckEvenOdd(3);
    }
}
