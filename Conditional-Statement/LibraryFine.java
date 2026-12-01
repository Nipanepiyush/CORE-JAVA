/* A library charges a fine for every book returned late. For first
5 days the fine is 50 paise, for 6-10 days fine is one rupee and
above 10 days fine is 5 rupees. If you return the book after 30
days your membership will be cancelled. Write a program to
accept the number of days the member is late to return the
book and display the fine or the appropriate message.   */

import java.util.Scanner;

public class LibraryFine {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("|| LIBRARY FINE MANAGEMENT ||");
        System.out.println("------------------------------------");

        System.out.print("ENTER THE NUMBER OF DAY YOU ARE LATE TO RETURN BOOK: ");
        int l = sc.nextInt();

        if (l <= 5)
            System.out.println("THE FINE IS 50 PAISE");
        else if (l == 6 && l <= 10)
            System.out.println("THE FINE IS ! RUPEE");
        else if (l == 10 && l <= 30)
            System.out.println("THE FINE IS 5 RUPEE");
        else
            System.out.println("CANCLED THE MEMBERSHIP");
    }
}
